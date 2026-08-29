package Intermedio;

import java.util.Scanner;

public class MiPrimeraMatriz36 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int[][] matriz = new int[3][3];

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                matriz[i][j] = leer.nextInt();

                System.out.print(matriz[i][j] + " ");

            }
            System.out.println();

        }
    }
}
