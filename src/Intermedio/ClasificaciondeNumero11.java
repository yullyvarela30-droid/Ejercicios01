package Intermedio;

import java.util.Scanner;

public class ClasificaciondeNumero11 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int numero = 0;
        System.out.println("Ingrese un numero");
        numero = leer.nextInt();

        if (numero < 0) {
            System.out.println("Es negativo");
        } else {
            if (numero == 0) {
                System.out.println("Es cero");
            } else {

                if (numero % 2 == 0) {
                    System.out.println("Es positivo par");
                } else {
                    System.out.println("Es positivo impar");
                }

            }
        }
    }
}
