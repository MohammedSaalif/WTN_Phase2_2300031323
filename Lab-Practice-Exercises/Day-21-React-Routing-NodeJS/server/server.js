import http from 'node:http'
import { readFile, createReadStream } from 'node:fs'
import { fileURLToPath } from 'node:url'
const studentsPath = fileURLToPath(new URL('./students.json', import.meta.url))
const port = Number(process.env.PORT || 3021)
function sendJson(response, status, body) {
  // Buffer ensures Content-Length counts UTF-8 bytes, not JS string characters.
  const payload = Buffer.from(JSON.stringify(body), 'utf8')
  response.writeHead(status, {'Content-Type':'application/json; charset=utf-8','Content-Length':payload.length})
  response.end(payload)
}
export const server = http.createServer((request,response) => {
  if (request.method !== 'GET') return sendJson(response,405,{message:'GET only'})
  if (request.url === '/students') {
    // Read stream demonstrates sending JSON in chunks without loading the entire file.
    const stream = createReadStream(studentsPath)
    stream.on('open',()=>{response.writeHead(200,{'Content-Type':'application/json; charset=utf-8'});stream.pipe(response)})
    stream.on('error',()=>sendJson(response,500,{message:'Unable to read students'}))
    return
  }
  if (/^\/students\/\d+$/.test(request.url)) {
    readFile(studentsPath,'utf8',(error,text)=>{
      if(error) return sendJson(response,500,{message:'Unable to read students'})
      const student = JSON.parse(text).find(s=>s.id===Number(request.url.split('/').pop()))
      sendJson(response,student?200:404,student || {message:'Student not found'})
    })
    return
  }
  sendJson(response,404,{message:'Route not found'})
})
if (process.argv[1] && fileURLToPath(import.meta.url) === process.argv[1]) server.listen(port,'127.0.0.1',()=>console.log('Student API on '+port))
