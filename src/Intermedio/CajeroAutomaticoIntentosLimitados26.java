package Intermedio;

import java.util.Scanner;

public class CajeroAutomaticoIntentosLimitados26 {
    static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        int intentos = 0, clave = 0;
        final  int CLAVE_CORRECTA = 1234;

        do {

            System.out.println("Ingrese la clave");
            clave = leer.nextInt();

            intentos++;


        }while (intentos < 3 && clave != CLAVE_CORRECTA);
            if (clave == CLAVE_CORRECTA){
                System.out.println("Ingreso valido");
            }else {
                System.out.println("Cuenta bloqueada");
            }
    }
}

