package notasdelogica.estructurasdecontrol;

import java.util.Scanner;

public class Rangos {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Si user tiene entre 1 a 100 puntos -> novato
        // Si user tiene entre 101 a 200 puntos -> intermedio
        // Si user tiene entre 201 a 300 puntos -> avanzado
        // si no tiene puntos -> sin nivel
        System.out.println("ingrese sus puntos");
        int puntos = sc.nextInt();

        if (puntos >= 1 && puntos <= 100) {
            System.out.println("Usuario Novato");
        } else if (puntos >= 101 && puntos <= 200) {
            System.out.println("Usuario Intermedio");
        } else if (puntos >= 201) {
            System.out.println("Usuario Avanzado");

        } else {
            if (puntos == 0) {

                System.out.println("Usuario sin nivel");
            } else {
                System.out.println("Puntos invalidos");
            }
        }
    }
}
