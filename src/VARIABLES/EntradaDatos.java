package VARIABLES;

import javax.swing.*;
import java.util.Scanner;

public class EntradaDatos {
    public static void main(String[] args) {

        //entrada de datos desde InputDialoge
        String nombr= JOptionPane.showInputDialog("Ingresar nombre :");
        //impresion de pantalla:
        JOptionPane.showMessageDialog(null, "Mi nombre es " +nombr);

        //entrada desde el scanner
        //1.Es llamar al escaner
        Scanner sc=new Scanner(System.in);
        //2.Pedir un dato
        System.out.printf("Ingresar dato : ");

        //3.guardar el dato: tipoDato variable=nomVariable.next________
        int edad =sc.nextInt();
        sc.nextLine(); // Limpia el buffer

        System.out.println("Ingresar mascota: ");
        String mascota=sc.nextLine();

        System.out.println(edad);
        //JOptionPane.showMessageDialog(null, "Mi edad es " +edad);

        System.out.println(mascota);
        JOptionPane.showMessageDialog(null,"Mi edad es:"+edad+  " Mi mascota es " + mascota);
    //Ejemplos del buffer
        System.out.println("Introduce un número:");
        int numero = sc.nextInt();
        sc.nextLine(); // Limpia el buffer

        System.out.println("Introduce tu nombre:");
        String nombre = sc.nextLine();

        System.out.println("Número: " + numero + ", Nombre: " + nombre);
        sc.close(); // Siempre cierra el scanner al finalizar
    }
}
