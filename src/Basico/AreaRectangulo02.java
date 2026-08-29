package Basico;

import java.util.Scanner;

public class AreaRectangulo02 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        double area = 0;
        double base = 0;
        double altura = 0;
        double perimetro = 0;
        System.out.println("Ingrese la base");
        base = leer.nextDouble();
        System.out.println("Ingrese altura");
        altura = leer.nextDouble();

        area = base * altura;
        perimetro = 2 * (base + altura);

        System.out.println(" El area del rectangulo es " + area + " El perimetro es " + perimetro);

    }
}
