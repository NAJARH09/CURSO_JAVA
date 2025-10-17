package STRINGS;

import java.util.Scanner;

public class EjerciciosSubString {
    public static void main(String[] args) {

        // Ejemplo base: substring() simple
        String texto = "Hola Mundo";
        System.out.println(texto.substring(5));
        // Resultado esperado: "Mundo"
        // Explicación: toma desde el índice 5 hasta el final (índices 5-9 → "Mundo")

        /*
        ===============================
        EJERCICIO 2: EXTRAER INICIALES
        ===============================
        Entrada: "Juan Pérez"
        Salida esperada: "JP"
        */

        // 1️.Crear el objeto Scanner (permite leer lo que el usuario escribe)
        Scanner sc = new Scanner(System.in);

        // 2️.Pedir al usuario su nombre completo
        System.out.println("Ingresar nombre:");
        //3. EL DATO SE GUARDA EN UNA VARIBLE CON SU TIPO DE DATO
        String nombre = sc.nextLine(); // nextLine() lee toda la línea (incluye espacios)

        /*
         * 💭 COMENTARIO (tu idea):
         * "Quiero extraer el primer carácter del nombre y del apellido."
         */




        // 1. Tomar la primera letra del nombre
        String sub = nombre.substring(0, 1);
        // substring(0,1): empieza en 0 (incluye esa posición) y llega antes del 1 (excluye esa posición)
        // Resultado: solo la primera letra del texto.

        // 4️- Encontrar el espacio entre nombre y apellido
        int espacio = nombre.indexOf(" ");
        // indexOf(" "): devuelve el índice donde aparece el primer espacio.
        // Ejemplo: "Juan Pérez" → el espacio está en la posición 4 (J=0, u=1, a=2, n=3, espacio=4)
        // Por eso usamos esa posición como referencia para saber dónde empieza el apellido.

        /*
         *  COMENTARIO (tu razonamiento original):
         * "Si uso nombre.length()-1 obtengo el último carácter,
         *  pero quiero el primer carácter después del espacio."
         *
         * 5.Retroalimentación:
         *  - Correcto: length() sirve cuando quieres acceder al final.
         *  - Pero aquí el final no nos sirve, necesitamos el punto justo después del espacio.
         */

        // 6. Extraer la primera letra del apellido
        String sub2 = nombre.substring(espacio + 1, espacio + 2);
        // El +1 sirve para saltar el espacio (si el espacio está en 4, empezamos en 5)//3
        // El +2 es el límite (no se incluye), así que obtenemos exactamente una letra.
        // substring(inicio, fin) → incluye inicio, excluye fin.



        /*
         * ⚠️ Nota importante:
         * Si usaras nombre.length() + 1 aquí, el programa fallaría
         * porque estarías pidiendo un índice que NO existe (fuera del rango del texto).
         */

        // 6️⃣ Imprimir las iniciales
        System.out.println("Mis iniciales: " +( sub + sub2).toUpperCase());
        // También podrías usar: System.out.println("Mis iniciales: " + (sub + sub2).toUpperCase());

        /*
         * 🧠 TEORÍA GENERAL DE STRING EN JAVA:
         * - Los índices comienzan en 0.
         * - substring(inicio, fin): incluye 'inicio' y excluye 'fin'.
         * - indexOf("x"): devuelve la posición del primer "x" encontrado.
         * - length(): da la longitud del texto (cantidad de caracteres).
         *
         * Estos tres métodos son la base para manipular cadenas de texto.
         */

        // Cerrar el Scanner (buena práctica)
        sc.close();
    }
}

/*
==========================================
💬 RESUMEN FINAL (retroalimentación general)
==========================================

✔ Muy buen razonamiento lógico.
✔ Usas correctamente substring() y indexOf().
✔ Entiendes que los índices son posiciones numéricas dentro del texto.
✔ Identificas bien cuándo usar +1 o -1 según lo que quieras incluir o excluir.
✔ Solo te faltaba entender por qué length() no aplica en este caso.

Siguiente paso sugerido:
→ Practica con nombres de tres palabras ("Juan Luis Pérez") para entender
cómo indexOf() solo detecta el primer espacio.
→ Luego podrías usar lastIndexOf(" ") para obtener el último espacio.

*/
