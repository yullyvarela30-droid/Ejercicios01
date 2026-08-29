package Basico;

public class ModularidadCalcularAreaRectangulo39 {
    static void main(String[] args) {

        double resultado1 = calcularAreaRectangulo(5, 3);
        double resultado2 = calcularAreaRectangulo(10, 4);
        double resultado3 = calcularAreaRectangulo(7, 2);

        System.out.println(resultado1);
        System.out.println(resultado2);
        System.out.println(resultado3);
    }

    public static double calcularAreaRectangulo(double base, double altura) {
        return base * altura;

    }
}


