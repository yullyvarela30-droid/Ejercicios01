package Intermedio;

import java.util.Scanner;

public class SeriedeFibonacci {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int  n = 0, anterior = 0, actual = 1, siguiente = 0;
        System.out.println("ingrese la cantidad de terminos");
        n = leer.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println(anterior);
            siguiente = anterior + actual;
            anterior = actual;
            actual = siguiente;

        }

    }
}
