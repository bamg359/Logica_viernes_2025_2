package notasdelogica;

public class Variable {





    public static void main(String[] args){


        String nombre; // Esto es declarar una variable de tipo cadena

        nombre = "Claudia"; // Esto es asignar un valor a la variable o inicializarla

        System.out.println("El nombre de la chica es: " + nombre); // Esto es concatener y mostrar el valor de la variable


        int numero = 10; // Declarar e inicializar una variable de tipo entero
        byte edad = 50; // Declarar e inicializar una variable de tipo byte
        short altura = 32500;// Declarar e inicializar una variable de tipo short
        long poblacion = 122222222L; // Declarar e inicializar una variable de tipo long
        float peso = 65.5f; // Declarar e inicializar una variable de tipo float
        double distancia = 12345.6789; // Declarar e inicializar una variable de tipo doubleb



        // Casting (conversiones entre tipos de datos)

        byte numeroByte= 127;
        short numeroShort = numeroByte; // Casting directo o implicito

        System.out.println("Valor de numeroShort: " + numeroShort);

        numeroShort = 128;

        numeroByte = (byte) numeroShort; // Casting explicito


        //Parseo de variables

        String transferencia = "1500000";

        int valorTransferencia = Integer.parseInt(transferencia); // Convertir String a int

        System.out.println("Valor de la transferencia en String: " + transferencia);
        System.out.println("Valor de la transferencia: " + valorTransferencia);

        transferencia = transferencia + 500000;
        valorTransferencia = valorTransferencia + 500000;

        System.out.println("Valor de la transferencia en String despues de sumar 500000: " + transferencia);
        System.out.println("Valor de la transferencia despues de sumar 500000: " + valorTransferencia);


        valorTransferencia = 20000000;

        transferencia = String.valueOf(valorTransferencia); // Convertir int a String





    }
}
