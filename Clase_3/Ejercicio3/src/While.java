public class While {
    public static void main(String[] args) {
        
        int mesasPorLimpiar = 3;
while (mesasPorLimpiar > 0) {// miuentras mesa por limpiar sea mayor a cero entonces imprima
    System.out.println("Faltan " + mesasPorLimpiar + " mesas");
    mesasPorLimpiar--; // siempre dejar el valor  porque sino se crea el bucle infinito
}
System.out.println("Todo limpio!");
    }

}
