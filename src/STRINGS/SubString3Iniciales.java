package STRINGS;
import java.util.Scanner;
public class SubString3Iniciales {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresar nombre completo (nombre y dos apellidos):");
        String nombre = sc.nextLine(); // Ejemplo: "Juan Luis Pérez"

        /*
         *  Objetivo:
         * Extraer las iniciales de un nombre con tres palabras.
         * Salida esperada: "JLP"
         */

        // 1️⃣ Primera inicial (fácil, siempre el primer carácter)
        String inicial1 = nombre.substring(0, 1);

        // 2️⃣ Encontrar el primer espacio
        int primerEspacio = nombre.indexOf(" ");

        // 3️⃣ Encontrar el último espacio
        int ultimoEspacio = nombre.lastIndexOf(" ");

        /*
         * 💬 Explicación:
         * indexOf(" ") devuelve la primera posición del espacio.
         * lastIndexOf(" ") devuelve la última posición del espacio.
         * Esto permite manejar nombres con dos espacios fácilmente.
         */

        // 4️⃣ Inicial del segundo nombre
        String inicial2 = nombre.substring(primerEspacio + 1, primerEspacio + 2);

        // 5️⃣ Inicial del último apellido
        String inicial3 = nombre.substring(ultimoEspacio + 1, ultimoEspacio + 2);

        /*
         * ⚠️ Nota:
         * substring(a, b) → incluye el índice a y excluye el b.
         * Por eso usamos +1 para saltar el espacio y +2 para tomar solo una letra.
         */

        // 6️⃣ Mostrar resultado
        System.out.println("Mis iniciales: "+ inicial1 + inicial2 + inicial3);
        // O también en mayúsculas:
        // System.out.println("Mis iniciales: " + (inicial1 + inicial2 + inicial3).toUpperCase());

        sc.close();

        /*
         * 🧠 REFLEXIÓN TEÓRICA:
         *  - indexOf() y lastIndexOf() son complementarios.
         *  - Si el texto tiene varios espacios, indexOf() solo encuentra el primero.
         *  - lastIndexOf() siempre encuentra el último.
         *  - substring() usa esos índices para “recortar” partes del texto.
         *
         *  En conjunto, te permiten manipular nombres con distintas estructuras.
         */
    }
}
