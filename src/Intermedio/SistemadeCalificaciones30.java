package Intermedio;

import java.util.Scanner;

public class SistemadeCalificaciones30 {
    static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        int n = 0, aprobados = 0, reprobados = 0;
        double suma = 0, nota = 0, promedio = 0;

        System.out.println("Ingrese la cantidad de estudiantes");
        n = leer.nextInt();

        for (int i = 1; i <= n; i++){

            System.out.println("Ingrese la nota del estudiante: " + i);
            nota = leer.nextDouble();

            suma += nota;
            if (nota >= 3.0){
                aprobados++;
                System.out.println("El estudiante aprobo");
            }else {
                reprobados++;
                System.out.println("El estudiante reprobo");

            }

        }
        promedio = suma / n;

        System.out.println("El promedio del curso es: " + promedio);
        System.out.println("Total de aprobados: " + aprobados);
        System.out.println("Total de reprobados: " + reprobados);
    }

}

