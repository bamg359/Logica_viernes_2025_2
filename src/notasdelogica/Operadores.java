package notasdelogica;

public class Operadores {


    public static void main(String[] args){

        // Operadores Aritmeticos +, - , *, /, %


        int num1 = 24;

        int num2 = 35;

        int suma = num1 + num2;

        System.out.println("La suma es: " + suma);

        int resta = num2 - num1;

        System.out.println("La resta es: " + resta);

        int multiplicacion = num1 * num2;

        System.out.println("La multiplicacion es: " + multiplicacion);

        int division = num2 / 8;

        System.out.println("La division es: " + division);

        int modulo = num2 % 8;

        System.out.println("El modulo es: " + modulo);


        // Operdores de comparacion: ==, !=, >, <, >=, <=

        int edad1 = 19;
        int edad2 = 25;

        System.out.println("¿Edad1 es igual a Edad2? " + (edad1 == edad2));
        System.out.println("¿Edad1 es diferente a Edad2? " + (edad1 != edad2));

        // Operadores logicos: &&, ||, !


        int key = 1234;

        int writeKey = 1235;

        String correo = "pp@mail.com";

        String writeCorreo = "pp@mail.com";

        boolean ingreso = (key == writeKey) && ( correo.equals(writeCorreo));


        System.out.println("¿El ingreso es correcto? " + ingreso);

        boolean acceso = (key == writeKey);


 // Operadores de Asignación += , -= , *= , /=, %=

        int age = 30;

        age += 5;

        System.out.println("La nueva edad es: " + age);

        String nombre = "Juan";

        nombre += " Perez";

        System.out.println("El nombre completo es: " + nombre);







    }
}
