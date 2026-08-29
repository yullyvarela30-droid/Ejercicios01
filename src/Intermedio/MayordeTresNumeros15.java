package Intermedio;

import java.util.Scanner;

public class MayordeTresNumeros15 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int numero1 = 0, numero2 = 0, numero3 = 0;

        System.out.println("Ingrese el numero 1");
        numero1 = leer.nextInt();
        System.out.println("Ingrese el numero 2");
        numero2 = leer.nextInt();
        System.out.println("Ingrese el numero 3");
        numero3 = leer.nextInt();

        if (numero1 > numero2) {

            if (numero1 > numero3) {
                System.out.println("Numero 1 es mayor");

            } else {
                System.out.println("Numero 3 es el mayor");

            }
        } else {

            if (numero2 > numero3) {
                System.out.println("Numero 2 es el mayor");

            } else {
                System.out.println("Numero 3 es el mayor");

            }
        }
    }
    }
