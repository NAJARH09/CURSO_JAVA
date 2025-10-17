package ARREGLOS;

public class BurbujaDemo {
    public static void main(String[] args) {
        //1.Crear el arreglo
        int[] notas = { 12,20,14,18};
        //2.tamaño del arreglo
        int n = notas.length;

        //3.Arreglo inical ,uando
        System.out.printf("Arreglo Inicial :");
        for(int x:notas){//recorrer (tipodeDato  variable :nombreArreglo)
            System.out.printf( x + " ");//impresion de dato de la variable
        }
        System.out.printf(" ");
        //algotirmo de burbuja
        for(int i=0; i<n-1;i++){
            //en este ciclo for --> iniciamos la variable x;x la variable es menor que el tamaño del arreglo menos 1 ,si son 4
            //elemenotos son 3 indices y de ahi se accede a los elementos,y luego lo incrementamos
            for (int j = 0; j < n - 1 - i; j++) {
                //aquí menos n-1-i :porque es menos poruqe el numero esta cambiando constantemente
                if (notas[j] > notas[j + 1]) {

                    //aqui si en el arreglo de j que es el segundo ,se compara con eso pero del costafo siendo mayor a cero
                    int aux = notas[j];//Se crea una auxiliar para ir poniendo los notas
                    notas[j] = notas[j + 1];//asi compares caada uno con el costado
                    notas[j + 1] = aux;// el arreglo del costafo va ser igual al auxiliar

                }
            }

        }
        System.out.printf(" ");
        //arreglo despues de la burbuja
        System.out.printf("Arreglo arreglado de menor a mayor : ");
        for(int x:notas){
            System.out.printf(x + " ");

        }
    }
}
/*
n - 1 - i significa: “Cada vez necesito hacer
una comparación menos porque el último elemento ya está ordenado”.
 */