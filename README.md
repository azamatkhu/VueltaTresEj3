# Vuelta Ciclista II: Ejercicio 3

**La organización de la Vuelta Ciclista ha decidido comenzar a registrar pequeñas incidencias**
**que puedan ocurrir durante una etapa, como caídas, averías o penalizaciones. Para ello**
**necesita ampliar la base de datos y desarrollar una herramienta que permita gestionarlas**

Creamos una tabla incidencias en nuestra base de datos. Luego, el programa con un menu va a preguntar por opciones, que usuario quiere realizar

1. Insertar nueva incidencia
2. Mostrar todas las incidencias
3. Mostrar incidencias de un ciclista

Con un switch se maneja estas opciones. En insertar nueva incidencia, se pide ID de ciclista y numero de etapa. Con un metodo auxiliar comprobar() se comprueba si existen estos datos en la tabla.
Despues, se inserta todo esto en la tabla incidencia.

En caso de mostrar todas las incidencias, simplemente ejecuta una consulta que se he encargado en sacar las incidencias de la tabla y con un ResultSet se muestran por la pantalla.

En caso de mostrar incidencias de un ciclista, se pide ID del ciclista y con esta ID se saca las incidencias.
