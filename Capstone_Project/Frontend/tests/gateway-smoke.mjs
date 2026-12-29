import assert from 'node:assert/strict';
import { randomUUID } from 'node:crypto';
if(process.env.WTN_SMOKE_CONFIRM!=='LOCAL_TEST_DB')throw Error('Set WTN_SMOKE_CONFIRM=LOCAL_TEST_DB only for your disposable local capstone database; this test creates records.');
const base='http://127.0.0.1:8080/api';
async function call(path,method='GET',body,token,expectStatus){
  const headers={};if(token)headers.Authorization='Bearer '+token;if(body && !(body instanceof FormData))headers['Content-Type']='application/json';
  const response=await fetch(base+path,{method,headers,body:body?(body instanceof FormData?body:JSON.stringify(body)):undefined,signal:AbortSignal.timeout(15000)});
  const text=await response.text();let payload;try{payload=JSON.parse(text);}catch{payload=text;}
  if(expectStatus)assert.equal(response.status,expectStatus,method+' '+path+' '+text);else assert(response.ok,method+' '+path+' '+response.status+' '+text);
  return payload;
}
async function waitFor(fn,label){let last;for(let i=0;i<20;i++){try{last=await fn();if(last)return last;}catch(e){last=e.message;}await new Promise(r=>setTimeout(r,1000));}throw Error(label+' was not observed after waiting: '+String(last));}
const tag=randomUUID().slice(0,8),password='Test-'+randomUUID(),agentMail='agent-'+tag+'@example.com',customerMail='customer-'+tag+'@example.com';
await call('/users/me','GET',undefined,undefined,401);
await call('/auth/register','POST',{name:'Test Agent '+tag,email:agentMail,password,role:'AGENT',ownerType:'AGENT'});
await call('/auth/register','POST',{name:'Test Customer '+tag,email:customerMail,password,role:'CUSTOMER'});
const agent=await call('/auth/login','POST',{email:agentMail,password}),customer=await call('/auth/login','POST',{email:customerMail,password});
assert.equal(agent.role,'AGENT');assert.equal(customer.role,'CUSTOMER');
const fixture={title:'Integration 2BHK '+tag,description:'Local disposable test fixture',city:'Vijayawada',locality:'Benz Circle',address:'Sample Test Street',lat:16.5,lng:80.65,bhk:2,type:'APARTMENT',purpose:'RENT',price:20000};
await call('/properties','POST',fixture,customer.token,403);
const property=await call('/properties','POST',fixture,agent.token);
assert(property.id,'The created property must have an ID');
await waitFor(async()=>{const search=await call('/search?city=Vijayawada&bhk=2&type=APARTMENT&purpose=RENT&page=0&size=50&sort=price%2Casc');return search.content.find(p=>p.id===property.id);},'Kafka indexed property in search');
const detail=await call('/properties/'+property.id);assert.equal(detail.title,fixture.title);
const enquiry=await call('/enquiries','POST',{propertyId:property.id,message:'Integration enquiry '+tag},customer.token);assert(enquiry.id);
const scheduledAt=new Date(Date.now()+86400000+19800000).toISOString().slice(0,10)+'T10:00:00';
const visit=await call('/visits','POST',{propertyId:property.id,scheduledAt},customer.token);assert(visit.id);
const agentLeads=await call('/enquiries','GET',undefined,agent.token);assert(agentLeads.some(e=>e.id===enquiry.id));
const agentVisits=await call('/visits','GET',undefined,agent.token);assert(agentVisits.some(v=>v.id===visit.id));
await call('/visits/'+visit.id+'/status','PATCH',{status:'CONFIRMED'},agent.token);
const ownVisits=await call('/visits','GET',undefined,customer.token);assert(ownVisits.some(v=>v.id===visit.id&&v.status==='CONFIRMED'));
const confirmation=await waitFor(async()=>{const n=await call('/notifications','GET',undefined,customer.token);return n.find(x=>String(x.message).toLowerCase().includes('confirm'));},'Customer visit confirmation notification');
await call('/notifications/'+confirmation.id+'/read','PATCH',undefined,customer.token);
const after=await call('/notifications','GET',undefined,customer.token);assert(after.some(n=>n.id===confirmation.id&&n.read===true));
if(process.env.WTN_ADMIN_EMAIL&&process.env.WTN_ADMIN_PASSWORD){const admin=await call('/auth/login','POST',{email:process.env.WTN_ADMIN_EMAIL,password:process.env.WTN_ADMIN_PASSWORD});assert.equal(admin.role,'ADMIN');const users=await call('/users','GET',undefined,admin.token);assert(users.some(u=>u.email===customerMail));const visits=await call('/visits','GET',undefined,admin.token);assert(visits.some(v=>v.id===visit.id));console.log('Admin account and dashboard APIs verified.');}else console.log('Admin coverage skipped: no local admin credentials provided.');
console.log('Gateway acceptance check completed: customer/agent registration, search, details, enquiry, visit confirmation, notification mark read, 401/403.');
