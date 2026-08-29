package Intermedio;

import java.util.Scanner;

public class IntegradorArreglosModularidad40 {
    static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        int[] numeros = new int[5];

        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Ingrese el numero " + (i + 1) + ":");
            numeros[i] = leer.nextInt();
        }

        double promedio = calcularPromedio(numeros);

        System.out.println("El promedio es: " + promedio);
    }

    public static double calcularPromedio(int[] numeros) {

        double suma = 0;

        for (int i = 0; i < numeros.length; i++) {
            suma += numeros[i];
        }

        return suma / numeros.length;

    }
}
