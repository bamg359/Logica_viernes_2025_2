package notasdelogica.estructurasdecontrol;

import java.util.Scanner;

public class Switch {


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Seleccione el espacio que desea reservar");
        System.out.println("1. Biblioteca \n" +
                "2. Coworking \n" +
                "3. Aula Sistemas \n" +
                "4. Auditorio \n" +
                "Seleccione una opcion valida");

        int opcion = sc.nextInt();

        switch(opcion){

            case 1:
                System.out.println("Usted ha reservado la biblioteca");
                break;
            case 2:
                System.out.println("Usted ha reservado el espacio de coworking");
                break;
            case 3:
                System.out.println("Usted ha reservado el aula de sistemas");
                break;
            case  4:
                System.out.println("Usted ha reservado el auditorio");
                break;
            default:
                System.out.println("Opcion no valida, intente de nuevo");
                break;



        }




    }
}
