import test from 'node:test'
import assert from 'node:assert/strict'
import { server } from './server.js'
test('real HTTP server streams array and serves IDs/errors', async () => {
  await new Promise(resolve=>server.listen(0,'127.0.0.1',resolve))
  try {
    const base='http://127.0.0.1:'+server.address().port
    let r=await fetch(base+'/students');assert.equal(r.status,200);assert.equal((await r.json()).length,5)
    r=await fetch(base+'/students/103');assert.equal(r.status,200);assert.equal((await r.json()).name,'Mira Desai')
    r=await fetch(base+'/students/999');assert.equal(r.status,404)
    r=await fetch(base+'/students',{method:'POST'});assert.equal(r.status,405)
  } finally { await new Promise(resolve=>server.close(resolve)) }
})
