package VARIABLES;
public class UsoMath {
    public static void main(String[] args) {

        //TIPO_DATO VARAIABLE=TIPO_DATO MATH.POW(N1,N2)
        int potencia = (int) Math.pow(5, 3);
        System.out.println("5^3 = " + potencia);

        int num = (int)(Math.random() * 10) +1;
        System.out.println("Aleatorio 1-10 = " + num);

        System.out.println("Min entre 3 y 7 = " + Math.min(2, 7));
        System.out.println("Max entre 3 y 7 = " + Math.max(3, 7));

        System.out.println("Redondeo de 4.5 = " + Math.round(4.5f));
        System.out.println("Raíz cuadrada de 16 = " + Math.sqrt(16));

        System.out.println("Máximo valor int = " + Integer.MAX_VALUE);
        System.out.println("Mínimo valor int = " + Integer.MIN_VALUE);

        int ale=Math.round((float)(Math.random()*10)+1);
        System.out.println(ale);
    }
}
