package Basico;

import java.util.Scanner;

public class ValidarNumeroPositivoconDoWhile19 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int numero;

        do {
            System.out.println("Ingrese un numero positivo");
            numero = leer.nextInt();
        }while (numero <= 0);
    }
}
