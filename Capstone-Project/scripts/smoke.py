#!/usr/bin/env python3
"""Real HTTP acceptance against the live gateway; no mocks or fake output."""
import os, json, time, uuid, urllib.request, urllib.error, datetime
from zoneinfo import ZoneInfo
from pathlib import Path
BASE=os.environ.get("CAPSTONE_URL","http://127.0.0.1:8080/api")
SUFFIX=uuid.uuid4().hex[:10]
PASSWORD="LocalTest"+uuid.uuid4().hex[:16]
def call(method,path,data=None,token=None,expected=200,raw=None,content_type="application/json"):
    headers={"Accept":"application/json"}
    if data is not None or raw is not None:headers["Content-Type"]=content_type
    if token:headers["Authorization"]="Bearer "+token
    req=urllib.request.Request(BASE+path,data=raw if raw is not None else (json.dumps(data).encode() if data is not None else None),headers=headers,method=method)
    try:
        with urllib.request.urlopen(req,timeout=12) as response:status=response.status;body=response.read();mime=response.headers.get("Content-Type","")
    except urllib.error.HTTPError as e: status=e.code;body=e.read();mime=e.headers.get("Content-Type","")
    if status!=expected:raise AssertionError(f"{method} {path}: expected {expected}, got {status} {body[:250]!r}")
    print(f"PASS {method} {path}: {status}",flush=True)
    return json.loads(body) if "json" in mime and body else body
def wait_for(path,token,predicate,attempts=35):
    for _ in range(attempts):
        try: result=call("GET",path,token=token)
        except (AssertionError,OSError):time.sleep(2);continue
        if predicate(result):return result
        time.sleep(2)
    raise AssertionError(f"Timed out waiting for {path}")
for _ in range(60):
    try:call("GET","/search");break
    except (AssertionError,OSError):time.sleep(2)
else:raise RuntimeError("Gateway did not become ready")
call("GET","/users/me",expected=401)
call("POST","/auth/register",{"name":"Forbidden","email":f"invalid-{SUFFIX}@example.test","password":PASSWORD,"role":"ADMIN"},expected=400)
def register(role):
    email=f"capstone-{role.lower()}-{uuid.uuid4().hex[:8]}-{SUFFIX}@example.test"
    profile=call("POST","/auth/register",{"name":"Test "+role,"email":email,"password":PASSWORD,"role":role,"ownerType":"AGENT" if role=="AGENT" else None},expected=201)
    auth=call("POST","/auth/login",{"email":email,"password":PASSWORD});assert auth["id"]==profile["id"] and auth["role"]==role
    wait_for("/users/me",auth["token"],lambda p:p["id"]==auth["id"])
    return auth
agent=register("AGENT");customer=register("CUSTOMER");other=register("AGENT")
a,c,b=(x["token"] for x in (agent,customer,other))
call("GET","/users",token=c,expected=403)
payload={"title":"Acceptance 2BHK "+SUFFIX,"description":"Synthetic acceptance property","city":"Vijayawada","locality":"Benz Circle","address":"Sample Lane","lat":16.4972,"lng":80.648,"bhk":2,"type":"APARTMENT","purpose":"RENT","price":18000}
call("POST","/properties",payload,c,403)
prop=call("POST","/properties",payload,a,201);pid=prop["id"]
assert prop["agentId"]==agent["id"]
assert call("GET",f"/properties/{pid}")["title"]==payload["title"]
call("PUT",f"/properties/{pid}",payload,b,403)
# Actual multipart upload of a small original test PNG with PNG signature.
png=(Path(__file__).resolve().parents[1]/"postman/test-image.png").read_bytes()
boundary="test-"+SUFFIX
header=f'--{boundary}\r\nContent-Disposition: form-data; name="file"; filename="test.png"\r\nContent-Type: image/png\r\n\r\n'
body=header.encode()+png+f'\r\n--{boundary}--\r\n'.encode()
url=call("POST",f"/properties/{pid}/images",token=a,expected=201,raw=body,content_type="multipart/form-data; boundary="+boundary)["url"]
assert call("GET",url.removeprefix("/api"))==png
wait_for("/search?city=Vijayawada&bhk=2&purpose=RENT&size=100",None,lambda p:any(v["id"]==pid and v["images"] for v in p["content"]))
enquiry=call("POST","/enquiries",{"propertyId":pid,"message":"Is the rental still available?"},c,201)
assert any(e["id"]==enquiry["id"] for e in call("GET","/enquiries",token=a))
call("PATCH",f"/enquiries/{enquiry['id']}/status",{"status":"RESPONDED"},a)
slot=(datetime.datetime.now(ZoneInfo("Asia/Kolkata"))+datetime.timedelta(days=2)).replace(minute=0,second=0,microsecond=0).replace(tzinfo=None).isoformat()
visit=call("POST","/visits",{"propertyId":pid,"scheduledAt":slot},c,201)
call("POST","/visits",{"propertyId":pid,"scheduledAt":slot},c,409)
call("PATCH",f"/visits/{visit['id']}/status",{"status":"CONFIRMED"},c,403)
assert any(v["id"]==visit["id"] for v in call("GET","/visits",token=a))
assert call("PATCH",f"/visits/{visit['id']}/status",{"status":"CONFIRMED"},a)["status"]=="CONFIRMED"
notifications=wait_for("/notifications",c,lambda rows:any(f"Site visit #{visit['id']} confirmed" in n["message"] for n in rows))
n=next(n for n in notifications if f"Site visit #{visit['id']} confirmed" in n["message"])
assert call("PATCH",f"/notifications/{n['id']}/read",token=c)["read"]
admin=call("POST","/auth/login",{"email":os.environ["ADMIN_EMAIL"],"password":os.environ["ADMIN_PASSWORD"]})["token"]
assert any(u["id"]==customer["id"] for u in call("GET","/users",token=admin))
assert any(v["id"]==visit["id"] for v in call("GET","/visits",token=admin))
assert any(p["id"]==pid for p in call("GET","/properties",token=admin))
call("PATCH",f"/properties/{pid}/status",{"status":"RENTED"},a)
wait_for("/search?city=Vijayawada&bhk=2&size=100",None,lambda p:all(v["id"]!=pid for v in p["content"]))
call("DELETE",f"/properties/{pid}",token=a,expected=204)
print("PASS complete backend acceptance with actual JWT roles, MySQL, Eureka/gateway, Feign, Kafka, upload, search, notifications.",flush=True)
