# ProyectoIntegrados-AplicacionesWeb
Proyecto integrador que conecta microservicios Spring + Node
# Como Correr el bot de telegram:
1. Se requiere java 21
2. Maven
3. Colocar las credenciales tanto en el token.txt y credenciales.txt:
   token.txt- se crea el archivo al mismo nivel que pom.xml y se coloca el token que da el bot en telegram colocando el token en una sola linea.
4. credenciales.txt- Al igual que el token se crea al mismo nivel y se colocan las credenciales del basic auth que se configuraron en el servicio principal con el formato usuario:contrasena.
5. Finalmente correr el programa desde la clase Main.

links de los servicios:
Servicio auxiliar:
https://energetic-joy-production-b8efa61d.up.railway.app 
Servicio Spring:
https://proyectointegrados-aplicacionesweb-production-9c1a3f57.up.railway.app
botName:
test_neriwebbot
Credenciales de Basic Auth 
User: Maru
Password: M4ru$Test
Porcentajes de descuento de cada categoria , mas aparte una regla de si es mayor a 3000 se agrega un descuento de 5, por default tiene un 2 porciento:
Tecnologia: 10
Hogar: 5
Deportes: 15
Ropa:10
