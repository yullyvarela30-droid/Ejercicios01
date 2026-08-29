package Intermedio;

import java.util.Scanner;

public class FactorialdeunNumero22 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        long factorial = 1;
        int n = 0;
        System.out.println("Ingrese un numero");
        n = leer.nextInt();

        for (int i = 1; i <= n; i++) {

            factorial *= i;

        }
        System.out.println("El resultado es: " + factorial);
    }
}