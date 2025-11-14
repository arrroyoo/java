import java.util.Scanner;

public class parquing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce la matricula del vehiculo: ");
        String matricula = sc.nextLine();

        System.out.println("Introduce el tipo de vehiculo: ");
        String vehiculo = sc.nextLine();

        System.out.println("Introduce el tipo de estacionamiento: ");
        String estacionamiento = sc.nextLine();

        if (vehiculo.equals("Coche")) {
            System.out.println("Introduce el tipo de estacionamiento (A,B,C): ");
        } if (estacionamiento.equals("A")) {
            System.out.println("El precio es de 3€ por hora");

        } else if (estacionamiento.equals("B")) {
            System.out.println("El precio es de 15€ con un 5% de descuento");

        } else if (estacionamiento.equals("C")) {
            System.out.println("El precio es de 30€ con un 5% de descuento");

        } if (vehiculo.equals("Moto")) {
            System.out.println("Introduce el tipo de estacionamiento (A,B,C): ");
        } else if (estacionamiento.equals("A")) {
            System.out.println("El precio es de 1€ por hora");
        } else if (estacionamiento.equals("B")) {
            System.out.println("El precio total es de 5€");

        } else if (estacionamiento.equals("C")) {
            System.out.println("El precio total es de 10€");
            
        }

    }




    }
