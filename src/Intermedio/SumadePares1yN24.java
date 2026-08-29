package Intermedio;

import java.util.Scanner;

public class SumadePares1yN24 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int n = 0, suma = 0;
        System.out.println("Ingrese un numero");
        n = leer.nextInt();


        for (int i = 1; i <= n; i++) {

            if (i % 2 == 0){

                suma += i;

            }

        }
        System.out.println("La suma de numeros pares es: " + suma);

    }
}
