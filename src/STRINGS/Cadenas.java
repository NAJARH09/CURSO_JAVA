package STRINGS;
import java.util.Scanner;

public class Cadenas {
    public static void main(String[] args) {

        //procedimiento de entrada de datos de Scanner

        //1.Importar el scanner
        Scanner sc = new Scanner(System.in);

        //2.Pedir el dato
        System.out.print("Escribe una palabra: ");

        //3.Guardar la palabra
        String palabra = sc.nextLine();

        /*ejercicio
        System.out.println("Escribe tu edad");
        int edad=sc.nextInt(); ----TIPODATO VARIABLE=NOMBRESCANNER.TIPODATO();
        System.out.println(edad);*/

        // 1. Longitud
        System.out.println("Longitud: " + palabra.length());

        // 2. Primer y último carácter
        System.out.println("TERCER caracter: " + palabra.charAt(2));//VARIABLE.CHARAT(INDICE)

        System.out.println("Último caracter: " + palabra.charAt(palabra.length() - 1));
        //para acceder al ultimo indice


        // 3. Comparaciones
        System.out.println("¿Es igual a 'Java'? " + palabra.equals("Java"));
        System.out.println("¿Es igual a 'Java' (ignora mayúsculas)? " + palabra.equalsIgnoreCase("Java"));

        // 4. Subcadena (sin primera ni última letra)
        if (palabra.length() > 2) {
            System.out.println("Subcadena interna: " + palabra.substring(1, palabra.length() - 1));
        } else {
            System.out.println("La palabra es demasiado corta para subcadena interna.");
        }

        sc.close();
    }
}

/*
palabra.equals:compara cadenas
------substrings:
        inicio: posición desde donde empieza a cortar (se incluye).
        fin: posición donde termina (no se incluye).
        Las posiciones en Java empiezan en 0.

 */
