package Intermedio;

import java.util.Scanner;

public class DescuentoporCompra14 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        double vlrTotal = 0, descuento = 0, vlrFinal = 0;
        System.out.println("Ingrese el valor total de la compra");
        vlrTotal = leer.nextDouble();

        if (vlrTotal < 50000){
            descuento = 0.0;
        } else if (vlrTotal <= 150000) {
            descuento = 0.05;

        } else if (vlrTotal <= 300000) {
            descuento = 0.10;
        }else{
            descuento = 0.15;
        }
        vlrFinal = vlrTotal - (vlrTotal * descuento);
        System.out.println("Valor final es: " + vlrFinal);
    }

}
