package Basico;

import java.util.Scanner;

public class MaximoyMinimo33 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int[] numeros = new int[8];
        int maximo = 0, minimo = 0;


        for (int i = 0; i < 8; i++) {
            System.out.println("Ingrese el numero " + (i + 1));
            numeros[i] = leer.nextInt();
        }
        maximo = numeros[0];
        minimo = numeros[0];

        for (int i = 1; i < 8; i++){

            if (numeros[i] > maximo){
                maximo = numeros[i];
            }
            if (numeros[i] < minimo){
                minimo = numeros[i];
            }
        }
        System.out.println("El numero maximo es: " + maximo);
        System.out.println("El numero minimo es: " + minimo);
    }
}
