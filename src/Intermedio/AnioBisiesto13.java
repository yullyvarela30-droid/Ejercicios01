package Intermedio;

import java.util.Scanner;

public class AnioBisiesto13 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int anio = 0;
        System.out.println("Ingrese un año");
        anio = leer.nextInt();

        if (anio % 4 == 0 && anio % 100 != 0 || anio % 400 == 0){
            System.out.println("Es año bisiesto");
        }else{
            System.out.println("No es año bisiesto");
        }
    }
}
