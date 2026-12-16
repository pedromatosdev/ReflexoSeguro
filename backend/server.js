const http = require('http');
const fs = require('fs');
const path = require('path');
const file = path.join(__dirname, 'games.json');
const read = () => { try { return JSON.parse(fs.readFileSync(file, 'utf8')); } catch { return []; } };
const send = (res, status, data) => { res.writeHead(status, {'Content-Type':'application/json; charset=utf-8','Access-Control-Allow-Origin':'*'}); res.end(JSON.stringify(data)); };
http.createServer((req,res)=>{
  if(req.method==='OPTIONS'){res.writeHead(204,{'Access-Control-Allow-Origin':'*','Access-Control-Allow-Methods':'GET,POST,OPTIONS','Access-Control-Allow-Headers':'Content-Type'});return res.end();}
  const url=new URL(req.url,'http://localhost'); const rows=read();
  if(req.method==='POST'&&url.pathname==='/games'){
    let raw='';req.on('data',c=>raw+=c);req.on('end',()=>{try{const g=JSON.parse(raw);if(typeof g.player!=='string'||typeof g.score!=='number'||typeof g.duration!=='number'||typeof g.newRecord!=='boolean'||typeof g.date!=='string')return send(res,400,{error:'Campos obrigatórios: player, date, score, duration, newRecord'});const saved={id:Date.now(),...g};rows.push(saved);fs.writeFileSync(file,JSON.stringify(rows,null,2));send(res,201,saved);}catch(e){send(res,400,{error:'JSON inválido'});}});return;
  }
  if(req.method==='GET'&&url.pathname==='/games/recent'){return send(res,200,rows.slice().sort((a,b)=>Date.parse(b.date)-Date.parse(a.date)).slice(0,Math.min(50,Number(url.searchParams.get('limit'))||10)));}
  if(req.method==='GET'&&url.pathname==='/games/top'){return send(res,200,rows.slice().sort((a,b)=>b.score-a.score||Date.parse(b.date)-Date.parse(a.date)).slice(0,Math.min(50,Number(url.searchParams.get('limit'))||10)));}
  send(res,404,{error:'Rota não encontrada'});
}).listen(process.env.PORT||3000,'0.0.0.0',()=>console.log(`API Reflexo Seguro na porta ${process.env.PORT||3000}`));
