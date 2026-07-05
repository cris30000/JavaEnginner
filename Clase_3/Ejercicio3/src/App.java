
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        /*
         * System.out.println("Nombre del cliente: ");
         * String nombre = sc.nextLine();
         * 
         * System.out.println("Cuantas personas en la mesa?: ");
         * int personas = sc.nextInt();
         * 
         * System.out.println("Mesa de " + nombre + " con " + personas + " personas");
         */

        // cuando se pregunta por un numro y utilizamos next int se debe limpiar el
        // buffer de entrada con nextLine para evitar problemas al leer la siguiente
        // cadena de texto
        // sc.nextLine(); // Limpiar el buffer de entrada

        System.out.println("Cuantas personas en la mesa?: ");
        int personas = sc.nextInt();
        sc.nextLine(); // Limpiar el buffer de entrada
        System.out.println("Nombre del cliente: ");
        String nombre = sc.nextLine();

        System.out.println("Mesa de " + nombre + " con " + personas + " personas");

        // ahora con valores

        double subtotal = 20000;
        boolean tieneCupon = true;

        boolean aplicaDescuento = subtotal > 100000 && tieneCupon;
        System.out.print("Aplica descuento?" + aplicaDescuento);

        int unidades = 5;
        double comoDecimal = unidades; // para convertir un entero a decimal
        System.out.println("Implicita:" + comoDecimal);

        double precio = 1990.75;
        int precioRecortado = (int) precio; /// convierte el numero en entero solamente sin decimales
        System.out.println("Casting:" + precioRecortado);
sc.close();

    }
}
