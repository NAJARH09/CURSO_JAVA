package VARIABLES;

public class Conversion {
    public static void main(String[] args) {
        //De string a int -float-double

        String texto = "123";   // un String con números
        int nuero = Integer.parseInt(texto);  // convierte a int
        double num=Double.parseDouble(texto);

        System.out.println("String original: " + texto);
        System.out.println("Número convertido: " + nuero);
        System.out.println("Double: " + num);

        //de numerico a string
        int numero = 456;

        // 3 formas de convertir a String
        String texto1 = String.valueOf(numero);//usando valueOf
        String texto2 = Integer.toString(numero);
        String texto3 = "" + numero;  // concatenación

        System.out.println("Número original: " + numero);
        System.out.println("Texto convertido: " + texto1);

        //ejemplo mixto
        String text = "50";
        int nu= Integer.parseInt(texto);   // String → int
        String nuevoTexto = String.valueOf(num); // int → String

        System.out.println("String original: " + text);
        System.out.println("Convertido a número: " + nu);
        System.out.println("Convertido de nuevo a String: " + nuevoTexto);


        //4.de int a float
        int numeroEntero = 25;

        // 1.Conversión implícita (automática)
        float numeroDecimal = numeroEntero;

        // 1.Conversión explícita (casting)
        float numeroDecimal2 = (float) numeroEntero;

        System.out.println("int: " + numeroEntero);
        System.out.println("float: " + numeroDecimal);


        //4.Conversion
        float numeroDecima = 12.75f;

        // Conversión explícita
        int numeroEnter = (int) numeroDecima;

        System.out.println("float: " + numeroDecima);
        System.out.println("int: " + numeroEnter);
    }
}
/*

STRING:NO ES UN PRIMITIVO ES UN OBJETO DE LA CLASE DE STRING


 */
