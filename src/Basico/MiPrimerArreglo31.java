package Basico;

import java.util.Scanner;

public class MiPrimerArreglo31 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int[] numeros = new int[5];

        for (int i = 0; i < 5; i++) {

            numeros[i] = leer.nextInt();

        }
        for (int i = 0; i < 5; i++){
            System.out.println(numeros[i]);

        }

    }
}
