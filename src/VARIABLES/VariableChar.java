package VARIABLES;

public class VariableChar {
    public static void main(String[] args) {
        //1.Declarar variables ,char tipo @
        char signo = '@';
        String email = "dmaris@gmail.com";
        boolean tieneArroba = false;//banderin para detener el programa

        //2.Recorrer la frase
        for (int x = 0; x < email.length(); x++) {
            if (email.charAt(x) == signo) {//para comparar el email con el signo se usa charAt(variable for)
                tieneArroba = true;
                break; // ya no seguimos buscando
            }
        }

        if (tieneArroba) {//dependiente
            System.out.println("Tiene un @");
        } else {
            System.out.println("Falta @");
        }
    }
}
