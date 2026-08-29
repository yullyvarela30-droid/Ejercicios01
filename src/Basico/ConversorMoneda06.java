package Basico;

import java.util.Scanner;

public class ConversorMoneda06 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        double pesos = 0, dolar = 0;
        final double TASA = 4000.0;

        System.out.println("Ingrese monto en pesos");
        pesos = leer.nextDouble();

        dolar = pesos / TASA;

        System.out.println("El monto en dolar es: " + dolar);

    }
}
