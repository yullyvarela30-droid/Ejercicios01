package Intermedio;

import java.util.Scanner;

public class PromediodeNCalificaciones25 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int n = 0;
        double suma = 0;
        double nota = 0;
        double promedio = 0;


        System.out.println("Ingrese las notas");
        n = leer.nextInt();

        for (int i = 1; i <= n; i++){

            System.out.println("Ingrese la nota: " + i);

            nota = leer.nextDouble();

            suma += nota;

        }
        promedio = suma / n;

        System.out.println("El promedio de calificaciones es: " + promedio);
    }

}

