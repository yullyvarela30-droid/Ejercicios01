package Basico;

import java.util.Scanner;

public class AprobadoReprobado10 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        double notaFinal = 0;
        System.out.println("Ingrese una nota");
        notaFinal = leer.nextDouble();

        if (notaFinal >= 3){
            System.out.println("Aprobado");

    }else {
            System.out.println("Reprobado");

        }
    }
}
