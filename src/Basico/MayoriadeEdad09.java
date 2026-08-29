package Basico;

import java.util.Scanner;

public class MayoriadeEdad09 {
    static void main(String[] args) {

        Scanner leer = new Scanner(System.in);
        int edad = 0;
        System.out.println("Ingrese edad");
        edad = leer.nextInt();

        if (edad >= 18){
            System.out.println("Es mayor de edad");
        }else{
            System.out.println("Es menor de edad");
        }


    }
}
