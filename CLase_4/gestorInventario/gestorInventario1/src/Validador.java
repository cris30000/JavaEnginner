import java.util.Scanner;

public  class Validador {

    public static int leerEntero(Scanner sc, String mensaje) {
       while (true) {
             System.out.print(mensaje);
            if (sc.hasNextInt()) {
                int valor = sc.nextInt();
                sc.nextLine(); // Limpiar el buffer
                return valor;
            } else {
                System.out.println("Entrada inválida. Por favor, ingrese un número entero.");
                sc.next(); // Limpiar el buffer
            }
        }

}


public static double leerDecimal(Scanner sc, String mensaje) {
    while (true) {
        System.out.print(mensaje);
        if (sc.hasNextDouble()) {
            double valor = sc.nextDouble();
            sc.nextLine(); // Limpiar el buffer
            return valor;
        } else {
            System.out.println("Entrada inválida. Por favor, ingrese un número decimal.");
            sc.next(); // Limpiar el buffer
        }
    }
}

public static String leerTexto(Scanner sc, String mensaje) {
    System.out.print(mensaje);
    return sc.nextLine();
}
 }
