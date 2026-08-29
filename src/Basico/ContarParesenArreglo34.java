package Basico;

import java.util.Scanner;

public class ContarParesenArreglo34 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int[] numeros = new int[10];
        int pares = 0;


        for (int i = 0; i < 10; i++) {
            numeros[i] = leer.nextInt();

            if (numeros[i] % 2 == 0){
                pares++;
            }
            System.out.println("Los elementos pares son: " + pares);

        }



    }
}
