package Basico;

public class PrimeraVariable01 {
    static void main(String[] args) {
        int age = 46;
        String fullName = "Yully Varela";
        double height = 1.57;
        boolean status = true;
        String  statusText ="";

        if (status){

            statusText = "Estoy matriculado";
        }else {
            statusText = "No estoy matriculado";
        }

        System.out.println("Hola, soy " + fullName + " Mi edad es " + age + " anos, mido " + height + " y  " + statusText);
    }
}



