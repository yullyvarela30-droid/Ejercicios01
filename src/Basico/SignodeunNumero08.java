package Basico;

import java.util.Scanner;

public class SignodeunNumero08 {
    static void main(String[] args) {

        Scanner leer = new Scanner(System.in);
        double numero = 0;

        System.out.println("Ingrese el numero");
        numero = leer.nextDouble();

        if (numero == 0){
            System.out.println("El numero es 0");
        } else if (numero > 0) {
            System.out.println("El numero es positivo");
            
        }
        else {
            System.out.println("El numero es negativo");
        }


    }
}

