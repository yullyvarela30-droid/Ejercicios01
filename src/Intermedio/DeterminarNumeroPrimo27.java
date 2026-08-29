package Intermedio;

import java.util.Scanner;

public class DeterminarNumeroPrimo27 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int n = 0, divisores = 0;

        System.out.println("Ingrese un numero mayor a 1");
        n = leer.nextInt();

        for (int i = 2; i < n; i++){

           if (n % i == 0){
               divisores++;


           }

        }
        if (divisores == 0) {
            System.out.println("El numero es primo");
        } else {
            System.out.println("El numero no es primo");
        }

    }
}
