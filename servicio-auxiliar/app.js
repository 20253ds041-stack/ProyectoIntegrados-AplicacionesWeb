const express = require("express");
const app = express();
const PORT = process.env.PORT || 3000;
app.use(express.json());
app.get("/",(req,res)=>{
    res.json({servicio : "auxiliar",estado:"ok"});
});

const DESCUENTOS = {
  "Tecnologia": 10,
  "Hogar": 5,
  "Deportes": 15,
  "Ropa":10
};

app.get("/api/discount", (req, res) => {
  const precio = parseFloat(req.query.price);
  const categoria = req.query.category || "";

  if (isNaN(precio)) {
    return res.status(400).json({ message: "El precio es requerido y debe ser numerico" });
  }
  if (!categoria.trim()) {
    return res.status(400).json({ message: "Debe tener una categoria" });
  }
  let porcentaje = DESCUENTOS[categoria] || 2;
    if (precio > 3000) {
    porcentaje += 5;
    }

  const precioFinal = Math.round(precio * (1 - porcentaje / 100) * 100) / 100;

  res.json({
    price: precio,
    category: categoria,
    porcent: porcentaje,
    finalPrice: precioFinal
  });
});
app.listen(PORT, () => {
  console.log("Servicio auxiliar corriendo en el puerto " + PORT);
});
