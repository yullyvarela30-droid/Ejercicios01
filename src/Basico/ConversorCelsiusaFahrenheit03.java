package Basico;

import java.util.Scanner;

public class ConversorCelsiusaFahrenheit03 {
    public static void main(String[] args){

        Scanner leer = new Scanner(System.in);
        double Celsius = 0;
        double Fahrenheit = 0;

        System.out.println("Ingrese la temperatura en Celsius");
        Celsius = leer.nextDouble();

        Fahrenheit = (Celsius * 9.0 / 5.0) + 32;
        System.out.printf("La temperatura en Fahrenheit es : %.2f%n", Fahrenheit);

    }
}
