package Intermedio;

import java.util.Scanner;

public class MenuconWhile23 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 3){

            System.out.println("*****MENU*****");

            System.out.println("1. Sumar\n 2. Restar\n 3. Salir\n");
            opcion = leer.nextInt();

            switch (opcion ){
                case 1:
                    System.out.println("Has elegido sumar"); break;
                case 2:
                    System.out.println("Has elegido restar"); break;
                case 3:
                    System.out.println("Salir del programa"); break;
            }
        }

    }
}
