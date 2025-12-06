package notasdelogica.estructurasdecontrol;

public class WhileContadorImpares {


    public static void main(String[] args) {

        int contador = 1;

        while(contador <= 100){

            if(contador % 2 != 0){
                System.out.println("Numero impar: " + contador);
            }

            contador++;
        }


    }
}
