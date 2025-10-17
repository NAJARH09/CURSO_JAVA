package STRINGS;

public class ManupulacionCadenas {
    public static void main(String[]args){
        String saludo = "Hola";
        saludo = saludo + " Mundo";
        saludo = saludo + " Cruel";

        System.out.println(saludo);
       /*
    Dibuja o explica cuántos objetos String se crean y por qué.
    Se crean tres objetos String:
       1. "Hola"
       2. "Hola Mundo"
       3. "Hola Mundo Cruel"
    Cada vez que usamos el operador +, se crea un nuevo objeto String,
    porque los objetos String son inmutables (no se pueden modificar).

    ¿Qué pasa con los anteriores objetos cuando reasignas la variable?
    Los objetos anteriores quedan sin referencia.
    La variable 'saludo' deja de apuntar al valor anterior y pasa a referirse al nuevo.
    Los objetos que ya no tienen ninguna referencia quedan "huérfanos" en memoria.

    ¿Qué rol cumple el Garbage Collector aquí?
    El Garbage Collector libera automáticamente la memoria
    ocupada por los objetos huérfanos, cuando el sistema lo considera necesario.
    No ocurre inmediatamente, sino de forma automática y controlada por la JVM.
*/


    }
}

