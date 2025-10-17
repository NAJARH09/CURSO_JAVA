package VARIABLES;

import javax.swing.*;

public class ConversionNumerica {
    public static void main(String[] args) {
        String texto = "123";   // un String con números
        int numero = Integer.parseInt(texto);  // convierte a int

        System.out.println("String original: " + texto);
        System.out.println("Número convertido: " + numero);

    }
}
