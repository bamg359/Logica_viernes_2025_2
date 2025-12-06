package notasdelogica.estructurasdecontrol;

public class IfAnidado {

    public static void main(String[] args) {
        int numero = 2;

        if(numero > 0){
            System.out.println("Numero positivo");
        }else if(numero == 0){
            System.out.println("Numero es cero");
        }else{
            System.out.println("Numero negativo");
        }
    }
}
