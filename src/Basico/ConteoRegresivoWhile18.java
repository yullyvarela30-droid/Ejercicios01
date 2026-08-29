package Basico;

import java.util.Scanner;

public class ConteoRegresivoWhile18 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        System.out.println("Ingrese un numero entero positivo");
        int numero = leer.nextInt();
        int contador = numero;

        while (contador >= 1){
            System.out.println(contador);
            contador--;

        }

    }
}
