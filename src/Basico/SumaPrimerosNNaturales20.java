package Basico;

import java.util.Scanner;

public class SumaPrimerosNNaturales20 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int n = 0;
        System.out.println("Ingrese numero natural");
        n = leer.nextInt();
         int suma = 0;

         for (int i= 1; i <= n; i++){
             suma = suma + i;


         }
        System.out.println(" La suma de los primeros numeros naturales es: "  +  suma);


    }
}
