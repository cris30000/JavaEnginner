// public es un modificador de accseo cualquiera puede llamarla
public class Metodos {
    public static void main(String[] args) {// void es nu metodo sin retorno me muetsra una impresion
        double propina = calcularPropina(80000, 0.10);
        System.out.println("Propina: " + propina);
    }

    static double calcularPropina(double subtotal, double porcentaje) {
        return subtotal * porcentaje;// esto tiene retorno
    }
}