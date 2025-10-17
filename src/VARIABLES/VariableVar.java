package VARIABLES;

public class VariableVar {
    public static void main(String[] args) {

        //1.declarar variables
        char signo = '.';
        String email = "dmaris@gmail.com";
        boolean estado = false;

        //2.Recorrer el email

        for (int x = 0; x < email.length(); x++) {
            if (email.charAt(x)==signo){
                //email es igual a lo que se esta comparando
                estado=true;
                break;
            }
        }
        if(estado){
            System.out.println(email);
            System.out.printf("Tiene punto");
        }else{
            System.out.printf("No tiene punto");
        }
    }
}