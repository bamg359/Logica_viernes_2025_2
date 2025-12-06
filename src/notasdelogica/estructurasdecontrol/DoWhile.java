package notasdelogica.estructurasdecontrol;

import java.util.Scanner;

public class DoWhile {


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int respuesta = 0;

        do{

            System.out.println("Desea solicitar algo? Si(1) No(0)");

            respuesta = sc.nextInt();

            if(respuesta == 1){
                System.out.println("Ingrese su pedido");

                System.out.println("Cuantos items desea?");
                int items = sc.nextInt();
                sc.nextLine(); // Limpiar el buffer
                int item = 0;
                while(item < items){
                    System.out.println("Agregue su producto:");
                    String producto = sc.next();
                    item++;
                }

            }else{
                System.out.println("Gracias por su visita");
            }
        }while(respuesta != 0);
    }
}
