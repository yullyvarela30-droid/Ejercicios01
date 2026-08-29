package Intermedio;

import java.util.Scanner;

public class CalculadoraMasaCorporal12 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        double peso = 0, estatura = 0;
        double imc = 0;

        System.out.println("Ingrese el peso");
        peso = leer.nextDouble();
        System.out.println("Ingrese estatura");
        estatura = leer.nextDouble();

        imc = peso / (estatura * estatura);

        if (imc < 18.5){
            System.out.println("Bajo peso");

        } else if (imc >=18.5 && imc <=24.9) {
            System.out.println("Normal");
        } else if (imc >=25 && imc <=29.9) {
            System.out.println("Sobrepeso");
        } else {
            System.out.println("Obesidad");

        }

    }
}
