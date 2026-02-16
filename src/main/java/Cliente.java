import Fabricas.*;

import java.util.Scanner;

public class Cliente {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Seleccione tipo de menú: ");
        System.out.println("1. Vegetariano");
        System.out.println("2. Gourmet");
        System.out.println("3. Saludable");

        int opcion = sc.nextInt();

        MenuFactory factory;

        switch (opcion) {
            case 1:
                factory = new FabricaVegetariana();
                break;
            case 2:
                factory = new FabricaGourmet();
                break;
            case 3:
                factory = new FabricaSaludable();
                break;
            default:
                throw new IllegalArgumentException("Opción inválida");
        }

        Restaurante restaurante = new Restaurante(factory);

        System.out.println("Seleccione qué consumir: ");

        while (!restaurante.menuConsumido()) {
            if (restaurante.tieneEntrada())
                System.out.println("1. Entrada");
            if (restaurante.tienePlato())
                System.out.println("2. Plato Principal");
            if (restaurante.tieneBebida())
                System.out.println("3. Bebida");
            if (restaurante.tienePostre())
                System.out.println("4. Postre");

            int consumir = sc.nextInt();

            switch (consumir) {
                case 1:
                    restaurante.consumirEntrada();
                    break;
                case 2:
                    restaurante.consumirPlatoPrincipal();
                    break;
                case 3:
                    restaurante.consumirBebida();
                    break;
                case 4:
                    restaurante.consumirPostre();
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        }

        System.out.println("\nMenu consumido completamente. ¡Gracias por su visita!");
    }
}
