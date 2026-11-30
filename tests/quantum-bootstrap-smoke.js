/* No network, no provider code: executes the exact Kinetiq-owned bridge JS in Node, NOT QuickJS/JNI. */
const fs=require('node:fs');const path=require('node:path');const vm=require('node:vm');const assert=require('node:assert/strict');
const source=fs.readFileSync(path.join(__dirname,'../app/src/main/java/com/kinetiq/player/fireos/RuntimeCore.kt'),'utf8');
const code=source.match(/private val BOOTSTRAP="""([\s\S]*?)"""\.trimIndent\(\)/)[1];
let calls=[];let timers=0;
const ctx=vm.createContext({__kDelay:async ms=>{timers++;await new Promise(r=>setTimeout(r,Math.min(5,ms)));},__kEncode:s=>Buffer.from(s,'latin1').toString('base64'),__kDecode:s=>Buffer.from(s,'base64').toString('latin1'),__kinetiqFetchNative:async (url,h,m,b,o)=>{calls.push([url,JSON.parse(h),m,b,JSON.parse(o)]);return JSON.stringify(url==='/blocked'?{error:'Refused'}:{status:200,ok:true,url,headers:{'Content-Type':'application/json'},body:JSON.stringify({title:'Fixture',url})});}});
vm.runInContext(code,ctx);
(async()=>{
const run=s=>vm.runInContext(s,ctx);let n=0;
const check=(actual,expected)=>{assert.deepEqual(actual,expected);n++};
check(await run(`(async()=>{const r=await fetch('/q',{method:'POST',headers:[['Accept','application/json']],body:'{}',redirect:'manual'});return (await r.json())?.title??'none'})()`),'Fixture');
check(calls[0],['/q',{Accept:'application/json'},'POST','{}',{followRedirects:false}]);
check(await run(`(async()=>{const r=await fetch('/q');return r.headers.get('CONTENT-TYPE')})()`),'application/json');
check(await run(`(async()=>{const r=await fetch('/q');return r.headers.has('content-type')})()`),true);
check(await run(`(async()=>{const r=await fetch('/q');return [...r.headers.entries()][0][0]})()`),'content-type');
check(await run(`(async()=>{const a=await Promise.all([fetch('/a'),fetch('/b')]);return JSON.stringify(await Promise.all(a.map(async r=>(await r.json()).url)))})()`),'["/a","/b"]');
check(run(`btoa(atob('SGVsbG8='))`),'SGVsbG8=');
check(await run(`new Promise(r=>setTimeout(()=>r('timer'),1))`),'timer');
check(await run(`new Promise(r=>{let i=0;const id=setInterval(()=>{if(++i===2){clearInterval(id);r(i)}},1)})`),2);
check(await run(`fetch('/blocked').then(()=>false,e=>e.message==='Refused')`),true);
check(await run(`(async()=>{const r=await fetch('/q');return (await r.arrayBuffer()).byteLength>0})()`),true);
console.log(`QUANTUM bridge JS: ${n} assertions passed (Node fixture; no JNI or Android)`);
})().catch(e=>{console.error(e);process.exitCode=1});
