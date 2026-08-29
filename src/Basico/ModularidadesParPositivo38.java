package Basico;

public class ModularidadesParPositivo38 {
    static void main(String[] args) {

        boolean resultado1 = esPar(8);
        boolean resultado2 = esPar(7);
        boolean resultado3 = esPar(10);

        System.out.println(resultado1);
        System.out.println(resultado2);
        System.out.println(resultado3);
    }

    public static boolean esPar(int numero) {
        return numero % 2 == 0;

    }

}
