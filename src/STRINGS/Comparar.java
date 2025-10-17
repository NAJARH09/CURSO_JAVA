package STRINGS;

public class Comparar {
    public static void main(String[] args) {
        //compara dos cadenas
        String cadena1="luisa";
        String cadena2="Luisa";

        //usando equals
        if(cadena1.equalsIgnoreCase(cadena2)){
            System.out.printf("Es igual");
        }else{
            System.out.printf("No es igual");
        }
    }
}
