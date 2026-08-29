package Basico;

import java.util.Scanner;

public class ParoImpar07 {
    static void main(String[] args) {

        Scanner leer = new Scanner(System.in);
        int numero = 0;

        System.out.println("Ingrese el numero");
        numero = leer.nextInt();

        if (numero % 2 == 0) {
            System.out.println("El numero es par");
        } else {
            System.out.println("El numero es impar");

        }
    }
}