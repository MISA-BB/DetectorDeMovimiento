const express = require('express');
const app = express();
app.use(express.json());

app.post('/api/movimientos', (req, res) => {
  console.log('🎄 Movimiento recibido:', req.body);
  res.status(201).json({ ok: true });
});

app.listen(8080, '0.0.0.0', () => console.log('API en http://localhost:8080'));
