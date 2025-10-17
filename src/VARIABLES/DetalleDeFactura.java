package VARIABLES;

import java.util.Scanner;

public class DetalleDeFactura {
    public static void main(String[] args) {
        //1.importar
        Scanner x=new Scanner(System.in);
        //2.pedir
        System.out.println("Ingrese nombre : ");
        //guardar
        String nombre=x.nextLine();

        //dos precios
        //2.pedir
        System.out.println("Ingrese precio 1 : ");
        //guardar
        double precio1=x.nextDouble();
        //2.pedir
        System.out.println("Ingrese precio 2 : ");
        //guardar
        double precio2=x.nextDouble();
        //calcular el total
        double resultado=precio1+precio2;

        double impuesto=resultado *0.18;
        double finl=resultado+impuesto;
        System.out.println("La factura "+ nombre +" tiene un total " +
                resultado +  " con un impuesto de "+ impuesto+
                " el monto final es : " + finl);


    }
}
