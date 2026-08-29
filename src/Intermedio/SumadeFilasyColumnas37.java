package Intermedio;

import java.util.Scanner;

public class SumadeFilasyColumnas37 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int[][] matriz = new int[3][3];

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                matriz[i][j] = leer.nextInt();

            }
        }
        for (int i = 0; i < 3; i++) {

            int sumaFila = 0;

            for (int j = 0; j < 3; j++) {

                sumaFila += matriz[i][j];

            }

            System.out.println("Suma de la fila " + (i + 1) + ": " + sumaFila);
        }
        for (int j = 0; j < 3; j++) {

            int sumaColumna = 0;

            for (int i = 0; i < 3; i++) {

                sumaColumna += matriz[i][j];

            }
            System.out.println("Suma de la columna " + (j + 1) + ": " + sumaColumna);

        }
    }

}
