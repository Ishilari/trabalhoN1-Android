const express = require('express');
const meusDados = require('./dados.json'); 

const app = express();
const port = 3000; 

app.get('/api/dados', (req, res) => {
  res.json(meusDados);
});

app.listen(port, '0.0.0.0', () => {
  console.log(`Servidor rodando com sucesso em http://localhost:${port}`);
  console.log(`Para acessar seus dados, abra: http://localhost:${port}/api/dados`);
});