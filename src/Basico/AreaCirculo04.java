package Basico;

import java.util.Scanner;

public class AreaCirculo04 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        double radio = 0, area = 0, circunferencia = 0;

        System.out.println("Ingrese el radio de un circulo");
        radio = leer.nextDouble();

        area = Math.PI * Math.pow(radio, 2);
        System.out.println("El area del circulo es: " + area);

        circunferencia = 2 * Math.PI * radio;

        System.out.println("La circunferencia es: " + circunferencia);


    }
}
