package Basico;

import java.util.Scanner;

public class TabladeMultiplicar17 {
    static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        System.out.println("Ingrese un numero entero");
        int numero = leer.nextInt();

        for (int i = 1; i <= 10; i++){
            System.out.println(numero + " x " + i + " = " + (numero * i));


        }

    }
}
