package cl.duoc.retron.test;

import cl.duoc.retron.model.Tienda;
import java.util.Scanner;

public class PruebaConsola {

    void main() {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== RETRONEXUS =====");
        System.out.println("REGISTRO DE TIENDAS");
        System.out.println();

        try {
            System.out.print("Ingrese RUT: ");
            String rut = sc.nextLine();

            System.out.print("Ingrese nombre del local: ");
            String nombre = sc.nextLine();

            System.out.print("Ingrese teléfono: ");
            String telefono = sc.nextLine();

            System.out.print("Ingrese la capacidad total de consolas: ");
            int capacidad = Integer.parseInt(sc.nextLine());

            // Crear objeto
            Tienda tienda = new Tienda(rut, nombre, telefono, capacidad);

            System.out.println();
            System.out.println("¡TIENDA REGISTRADA CORRECTAMENTE!");
            System.out.println(tienda);

        } catch (IllegalArgumentException e) {

            System.out.println();
            System.out.println("ERROR: " + e.getMessage());

        }

        sc.close();
    }
}