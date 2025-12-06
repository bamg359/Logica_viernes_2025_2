package notasdelogica.estructurasdecontrol;

public class WhileAcumulador {


    public static void main(String[] args) {


        int contador = 1;

        int acumulador = 0;

        while(contador <= 10){

            acumulador = acumulador + contador;

            System.out.println("Valor del acumulador: " + acumulador);

            contador++;
        }



    }
}
