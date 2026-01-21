IF0004 - Desarrollo de Software II
Marvin Vinicio Castro Gonzalez
C01894


Tarea #2

I Parte: Investigue

A. Una hilera de caracteres es un objeto de tipo string que se 
conforma de multiples caracteres y se utilizan para almacenar 
informacion de texto.

Un ejemplo de una hilera de caracteres es:

String nombre = "Diana";
String id = "22314";
String codigo = "C418";

B. Un caracter es un tipo de dato primitivo que unicamente representa
una cosa (un caracter) y se escribe entre comillas simples, 
por ejemplo 'R', en cambio una hilera de caracteres es un tipo de
objeto que representa varios de estos valores, por ejemplo "R2D2".

C. A una hilera se le pueden realizar multiples operaciones:

Concatenación, se usa para unir hileras, por ejemplo:

String ejemplo = "Buenas " + "Tardes";

Obtener longitud:

int length = ejemplo.length; 

Obtener caracter por index:

"Calamar".charAt(0); 

Comparación:

"Hola".equals("Hola");

Buscar dentro de la hilera:

"Buenos dias".contains("dias");

Subcadenas:

String ejemplo = "Esqueleto".subString(0, 3); //Esqu

Convertir a mayusculas o minusculas:

"Hola".toUpperCase();
"Hola".toLowerCase();

Reemplazar parte de la hilera:

"Buenos dias".replace("dias", "noches");
