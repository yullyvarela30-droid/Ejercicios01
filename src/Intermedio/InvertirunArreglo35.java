package Intermedio;

import java.util.Scanner;

public class InvertirunArreglo35 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int[] numeros = new int[6];

        for (int i = 0; i < 6; i++) {
            numeros[i] = leer.nextInt();
        }
        for (int i = numeros.length - 1; i >= 0; i--) {

            System.out.println(numeros[i]);

        }


    }
}
