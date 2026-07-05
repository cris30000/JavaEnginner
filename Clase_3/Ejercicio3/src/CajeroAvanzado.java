import java.util.Scanner;

public class CajeroAvanzado {


    public static void main(String[] args) {
        // Cajereo tiene menu:
        // 1. Nuevo pedido
        // 2. Aplicar descuento
        // 3. Cerrar caja

        // El uso de switch. Con muchas options se usan de una
        // forma más clara.
        Scanner sc = new Scanner(System.in);

        int opcion = 0;
        boolean repetir = true;
        System.out.println("""
                --> Bienvevino al Cajero <--
                Por favor seleccione una opción:
                1. Nuevo pedido
                2. Aplicar Descuento
                3. Cerrar caja
                """);
        opcion = sc.nextInt();
        sc.nextLine();

        while (repetir) {
            switch (opcion) {
                case 1:
                    System.out.println("Nuevo Pedido");
                    repetir =false;
                    break;
                case 2:
                    System.out.println("Aplicar descuento");
                    repetir =false;

                    break;
                case 3:
                    System.out.println("Cerrar caja");
                    repetir =false;

                    break;
                default:
                    System.out.println("Opción Inválida");
                    opcion = sc.nextInt();

            }
        }

        sc.close();
    }

}