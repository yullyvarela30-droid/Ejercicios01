package Intermedio;

import java.util.Scanner;

public class TabladeMultiplicarCompleta21 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.println("Mostrar tabla de multiplicar completa");

        for (int i = 1; i <= 10; i++){
            System.out.println("Tabla de multiplicar es: " + i);
            for (int j = 1; j <= 10; j++){
                System.out.println( i + " x " + j + " = " + i * j);

            }


        }

    }
}
