package Basico;

import java.util.Scanner;

public class SumayPromediodeunArreglo32 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int[] numeros = new int[10];
        int suma = 0;
        double promedio = 0;

        for (int i = 0; i < 10; i++) {

            numeros[i] = leer.nextInt();

        }
        for (int i = 0; i < 10; i++){

            suma += numeros[i];

        }
        promedio = (double) suma / 10;

        System.out.println("La suma total es: " + suma);
        System.out.println("El promedio es: " + promedio);
    }
}
