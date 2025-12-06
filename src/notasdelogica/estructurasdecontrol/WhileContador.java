package notasdelogica.estructurasdecontrol;

public class WhileContador {



    // Contar de 1 al 100 en numero pares


    public static void main(String[] args) {


        int contador = 1;

        while(contador <= 100){

            if(contador % 2 == 0){
                System.out.println("Numero par: " + contador);
            }

            contador++;
        }



    }
}
