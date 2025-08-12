package ClaseMartes;

import java.util.Scanner;

public class TallerOperadoresLogicos {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese su peso en KG: ");
        String peso = scanner.nextLine();
        System.out.println("Ingrese su altura en metros: ");
        String altura = scanner.nextLine();

        double pesokg = Double.parseDouble(peso);
        double alturaMetros = Double.parseDouble(altura);

        double IMC =  pesokg / (alturaMetros * alturaMetros);
        System.out.println("Su IMC es: "+ IMC);

        int IMCint = (int) IMC;
        System.out.println("Su IMC es: "+ IMCint);

        // Ejercicio 2

        System.out.println("Ingrese la edad de juan: ");
        String Edad1 = scanner.nextLine();
        System.out.println("Ingrese la edad de pepito: ");
        String Edad2 = scanner.nextLine();

        int EdadJuan = Integer.parseInt(Edad1);
        int EdadPepito = Integer.parseInt(Edad2);


        System.out.println("Juan es mayor: " + (EdadJuan > EdadPepito));
        System.out.println("Pepito es mayor: " + (EdadPepito > EdadJuan));
        System.out.println("Tienen la misma edad: " + (EdadJuan == EdadPepito));

        // Ejercicio 3

        System.out.println("Ingrese la edad de juan: ");
        String Edadp1 = scanner.nextLine();
        System.out.println("Ingrese la edad de pepito: ");
        String Edadp2 = scanner.nextLine();

        int EdadPersona1 = Integer.parseInt(Edadp1);
        int EdadPersona2 = Integer.parseInt(Edadp2);


        System.out.println("Ambos son mayores de 18 años: " + (EdadPersona1 > 18 && EdadPersona2>18));
        System.out.println("Ambos son menores de 30 años: " + (EdadPersona1 < 30 && EdadPersona2< 30));
        System.out.println("Aguno es mayor de 50 años " + (EdadPersona1 > 50 || EdadPersona2 > 50));


    }

}
