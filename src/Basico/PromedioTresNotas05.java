package Basico;

import java.util.Scanner;

public class PromedioTresNotas05 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        double nota1 = 0, nota2 = 0, nota3 = 0, promedio = 0;

        System.out.println("Ingrese nota 1");
        nota1 = leer.nextDouble();

        System.out.println("Ingrese nota 2");
        nota2 = leer.nextDouble();

        System.out.println("Ingrese nota 3");
        nota3 = leer.nextDouble();

        promedio = (nota1 + nota2 + nota3) / 3.0;

        System.out.println("El promedio es: " + promedio);


    }
}
