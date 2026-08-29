package Intermedio;

import java.util.Scanner;

public class InvertirlosDigitosdeunNumero28 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int invertido = 0, numero = 0, digito = 0;

        System.out.println("Ingrese un numero entero positivo");
        numero = leer.nextInt();

        while (numero != 0){

            digito = numero % 10;

            invertido = invertido * 10 + digito;

            numero = numero / 10;

        }
        System.out.println("El numero invertido es: " + invertido);
    }

}
