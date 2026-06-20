
public class Condicionales {
    public static void main(String[] args) {
        double cuenta = 150000;
        if (cuenta >= 200000) {
            // imprima
            System.out.println("Aplica descuento");// porque se cumple la condicion
            System.out.println("Descuento VIP(15%)");
        } else if (cuenta > 100000) {
            System.out.println("Descuento Normal (10%)");
        } else {
            System.out.println("Sin descuento");
        }

    }

}
