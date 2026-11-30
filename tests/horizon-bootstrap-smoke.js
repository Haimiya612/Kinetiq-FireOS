/* Portable fixture for Kinetiq-owned JavaScript; Node, not Android or QuickJS JNI. */
const fs=require('node:fs'),path=require('node:path'),vm=require('node:vm'),assert=require('node:assert/strict');
const source=fs.readFileSync(path.join(__dirname,'../app/src/main/java/com/kinetiq/player/fireos/RuntimeCore.kt'),'utf8');
const bootstrap=source.match(/private val BOOTSTRAP="""([\s\S]*?)"""\.trimIndent\(\)/)[1];
let calls=[];const ctx=vm.createContext({__kUrl:(s,b)=>{const u=new URL(s,b||undefined);return JSON.stringify({origin:u.origin,protocol:u.protocol,hostname:u.hostname,host:u.host,port:u.port,pathname:u.pathname,search:u.search,hash:u.hash})},__kDelay:async()=>{},__kEncode:s=>Buffer.from(s,'latin1').toString('base64'),__kDecode:s=>Buffer.from(s,'base64').toString('latin1'),__kinetiqFetchNative:async (url,h,m,b,o)=>{calls.push(JSON.parse(h));return JSON.stringify({status:200,ok:true,headers:{'content-type':'text/plain'},body:'ok'})}});
vm.runInContext(bootstrap,ctx);let n=0;const check=(a,b)=>{assert.deepEqual(a,b);n++};const run=s=>vm.runInContext(s,ctx);
(async()=>{
check(run(`new URL('../watch?x=1','https://example.org/a/b').href`),'https://example.org/watch?x=1');
check(run(`(()=>{const u=new URL('/catalogue?q=old','https://example.org');u.searchParams.set('q','hello world');return u.href})()`),'https://example.org/catalogue?q=hello+world');
check(run(`new URLSearchParams('a=1&a=2').getAll('a').join(',')`),'1,2');
check(run(`new URLSearchParams({q:'a b&c'}).toString()`),'q=a+b%26c');
check(run(`(()=>{const h=new Headers({'X':'a'});h.append('X','b');return h.get('x')})()`),'a, b');
check(run(`new TextDecoder().decode(new TextEncoder().encode('Grüße 日本語'))`),'Grüße 日本語');
check(await run(`fetch('/x',{headers:new Headers({'Accept':'text/plain'})}).then(r=>r.headers['Content-Type'])`),'text/plain');
check(calls[0],{accept:'text/plain'});
check(run(`(()=>{module.exports.searchResults=async()=>42;return typeof module.exports.searchResults})()`),'function');
check(run(`(()=>{const u=new URL('https://example.org/path?a=1');u.search='?a=2';return u.searchParams.get('a')})()`),'2');
console.log(`HORIZON bootstrap: ${n} assertions passed (Node fixture)`);
})().catch(e=>{console.error(e);process.exitCode=1});
