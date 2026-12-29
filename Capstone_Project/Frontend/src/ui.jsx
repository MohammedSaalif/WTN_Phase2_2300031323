import React from 'react';
import { useCallback, useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import { errorText } from './api';
import { imagePath, label, money } from './validation';
export function useLoad(fetcher, dependencies = []) {
  const [state,setState] = useState({loading:true,error:'',data:null});
  const [revision,setRevision] = useState(0);
  const reload = useCallback(() => setRevision(n=>n+1),[]);
  useEffect(() => { let active = true; setState({loading:true,error:'',data:null}); Promise.resolve().then(fetcher).then(data => { if(active) setState({loading:false,error:'',data}); }).catch(e=>{if(active)setState({loading:false,error:errorText(e),data:null});}); return ()=>{active=false;}; }, [...dependencies,revision]);
  return {...state,reload};
}
export function Page({title,subtitle,children,action}) {return <section><header className="page-heading"><div><div className="eyebrow">ESTATEBRIDGE / WORKSPACE</div><h1>{title}</h1>{subtitle&&<p>{subtitle}</p>}</div>{action}</header>{children}</section>;}
export const Alert = ({children,success=false}) => children ? <div role={success?'status':'alert'} className={success?'alert success':'alert'}>{children}</div> : null;
export function LoadState({state,children}) {if(state.loading)return <p className="panel" role="status">Loading from the gateway…</p>;if(state.error)return <div className="panel"><Alert>{state.error}</Alert><button onClick={state.reload}>Retry</button></div>;return children(state.data);}
export const Empty = ({children='No matching records.'}) => <p className="empty">{children}</p>;
export function Field({name,caption,form,setForm,type='text',options,textarea=false,...props}) {const common={...props,name,value:form[name]??'',onChange:e=>setForm(old=>({...old,[name]:e.target.value}))};return <label className="field"><span>{caption}</span>{options?<select {...common}>{options.map(o=>typeof o==='string'?<option key={o} value={o}>{o?label(o):'Any'}</option>:<option key={o.value} value={o.value}>{o.label}</option>)}</select>:textarea?<textarea {...common}/>:<input type={type} {...common}/>}</label>;}
export const Status = ({value}) => <span className={'status status-'+String(value).toLowerCase()}>{label(value)}</span>;
export function Cover({property}) {const image=(property.images||[]).map(imagePath).find(Boolean); const [broken,setBroken]=useState(false); useEffect(()=>setBroken(false),[image]);return image&&!broken?<img className="cover" alt={property.title+' property'} src={image} onError={()=>setBroken(true)}/>:<div className="cover no-image" aria-label="No image available"><span>⌂</span><small>{image?'Image unavailable':'No photo uploaded'}</small></div>;}
export function PropertyCard({property:p}) {return <article className="property-card"><Link to={'/properties/'+p.id}><Cover property={p}/></Link><div className="card-body"><div className="row"><Status value={p.status}/><small>{label(p.purpose)}</small></div><h2><Link to={'/properties/'+p.id}>{p.title}</Link></h2><p>{p.locality}, {p.city}</p><div className="row"><span>{p.bhk} BHK · {label(p.type)}</span><strong>{money(p.price)}{p.purpose==='RENT'&&' / month'}</strong></div><Link className="secondary button" to={'/properties/'+p.id}>View property →</Link></div></article>;}
export function Table({headers,rows,empty='No records yet.'}) {if(!rows.length)return <Empty>{empty}</Empty>;return <div className="table-wrap"><table><thead><tr>{headers.map(h=><th key={h}>{h}</th>)}</tr></thead><tbody>{rows.map(([id,...cells])=><tr key={id}>{cells.map((cell,i)=><td key={i}>{cell}</td>)}</tr>)}</tbody></table></div>;}
