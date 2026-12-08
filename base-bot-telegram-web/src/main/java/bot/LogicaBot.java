package bot;

// ============================================================
//  LogicaBot.java  ->  LA LOGICA DE TU BOT (ESTE SI ES TUYO)
//
//  Por ahora es un ECO: responde exactamente lo mismo que le
//  escribas. Sirve para comprobar que tu bot ya quedo conectado
//  y respondiendo en Telegram.
//
//  Mas adelante, este metodo responder() es donde va la logica
//  de tu integradora: pedirle los datos a tu API con ClienteApi
//  y armar la respuesta.
// ============================================================
public class LogicaBot {

    private final ClienteApi api = new ClienteApi();

    public String responder(String mensaje) {
        if (mensaje == null || mensaje.isBlank()) {
            return "Escribe /ayuda para ver los comandos disponibles.";
        }

        String[] partes = mensaje.trim().split("\\s+", 2);
        String comando = partes[0].toLowerCase();
        String argumentos = partes.length > 1 ? partes[1].trim() : "";

        try {
            switch (comando) {
                case "/start":
                case "/ayuda":
                    return "Comandos disponibles:\n"
                            + "/productos - Ver todos los productos\n"
                            + "/categorias - Ver las categorías\n"
                            + "/crear nombre,precio,idCategoria - Crear producto\n"
                            + "Ejemplo: /crear Gorra,150.50,1";

                case "/productos":
                    String jsonProductos = api.get("/api/products");
                    if (jsonProductos == null || jsonProductos.equals("[]")) {
                        return "No hay productos registrados.";
                    }
                    return "Lista de productos:\n" + jsonProductos;

                case "/categorias":
                    String jsonCategorias = api.get("/api/categories");
                    if (jsonCategorias == null || jsonCategorias.equals("[]")) {
                        return "No hay categorías registradas.";
                    }
                    return "Lista de categorías:\n" + jsonCategorias;

                case "/crear":
                    return crearProducto(argumentos);

                default:
                    return "Comando no reconocido. Escribe /ayuda para ver opciones.";
            }
        } catch (Exception e) {
            return "Error al comunicar con la API: " + e.getMessage();
        }
    }

    private String crearProducto(String argumentos) throws Exception {
        String[] datos = argumentos.split(",");

        if (datos.length != 3) {
            return "Formato incorrecto.\nUsa: /crear nombre,precio,idCategoria\nEjemplo: /crear Gorra,150.50,1";
        }

        String nombre = datos[0].trim();
        double precio = Double.parseDouble(datos[1].trim());
        int idCategoria = Integer.parseInt(datos[2].trim());

        String json = String.format(
                "{\"name\":\"%s\",\"price\":%s,\"idCategory\":%d}",
                nombre, precio, idCategoria
        );
        
        int estadoHttp = api.post("/api/products", json);

        if (estadoHttp == 200 || estadoHttp == 201) {
            return "Producto '" + nombre + "' guardado correctamente.";
        }
        return "No se pudo guardar el producto. Código HTTP: " + estadoHttp;
    }
}