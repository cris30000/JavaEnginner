//import java.util.Scanner;// libreria para recibir datos por consola

import javax.swing.JOptionPane;// librterai para mostrar ventanas emergentes

public class App {
    public static void main(String[] args) throws Exception {

         System.out.println("Hello, World!");
/* 
    // declarara variables
        int  edad ;
        float promedio;
        double salario;
        String nombre;
        char sexo;
        boolean estado;



        

        //entrada de datos
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese su nombre: ");
        nombre = entrada.nextLine();
        System.out.print("Ingrese su edad: ");
        edad = entrada.nextInt();
        System.out.print("Ingrese su promedio: ");
        promedio = entrada.nextFloat();
        System.out.print("Ingrese su salario: ");
        salario = entrada.nextDouble();
        System.out.print("Ingrese su sexo (M/F): ");
        sexo = entrada.next().charAt(0);
        System.out.print("Ingrese su estado (true/false): ");
        estado = entrada.nextBoolean();

// salida de datos
 System.out.println("El nombre del estudiante es: " + nombre);
 System.out.println("La edad del estudiante es: " + edad);
 System.out.println("El promedio del estudiante es: " + promedio);
 System.out.println("El salario del estudiante es: " + salario);
 System.out.println("El sexo del estudiante es: " + sexo);
 System.out.println("El estado  del estudiante es: " + estado);
 System.out.println("El estudiante es: " + nombre + ", tiene " + edad + " años, su promedio es " + promedio + ", su salario es " + salario + ", su sexo es " + sexo + " y su estado civil es " + estado);

        
    }
}
*/

    // declarara variables para ventana emergente
        int  edad ;
        float promedio;
        double salario;
        String nombre;
        char sexo;
        boolean estado;

        // entrada de datos por ventana emergente// JOPTIONPANE dibuja un panel que recepciona informacion de un cuadro de dialogo
        nombre= JOptionPane.showInputDialog("Ingrese su nombre: ");
        edad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese su edad: ")); // convierte el dato ingresado a entero
        promedio = Float.parseFloat(JOptionPane.showInputDialog("Ingrese su promedio: ")); // convierte el dato ingresado a flotante
        salario = Double.parseDouble(JOptionPane.showInputDialog("Ingrese su salario: ")); // convierte el dato ingresado a double
        sexo = JOptionPane.showInputDialog("Ingrese su sexo (M/F): ").charAt(0); // convierte el dato ingresado a char
        estado = Boolean.parseBoolean(JOptionPane.showInputDialog("Ingrese su estado  (true/false): ")); // convierte el dato ingresado a boolean   


 // salida de datos para vertana emergente Y LE DIGO DIBUJEME UN PANEL Y MUESTREME UN MENSAJE DE DIALOGO CO NULL LE 
 //DIGO QUE SIEMPRE LIMPIE ESA VENTANA EMERGENTE ANTERIOR PARA MOSTRAR LA NUEVA INFORMACION

 JOptionPane.showMessageDialog(null, "El nombre del estudiante es: " + nombre);
 JOptionPane.showMessageDialog(null, "La edad del estudiante es: " + edad);
 JOptionPane.showMessageDialog(null, "El promedio del estudiante es: " + promedio);
 JOptionPane.showMessageDialog(null, "El salario del estudiante es: " + salario);
 JOptionPane.showMessageDialog(null, "El sexo del estudiante es: " + sexo);
 JOptionPane.showMessageDialog(null, "El estado  del estudiante es: " + estado);
 JOptionPane.showMessageDialog(null, "El estudiante es: " + nombre + ", tiene " + edad + " años, su promedio es " + promedio + ", su salario es " + salario + ", su sexo es " + sexo + " y su estado civil es " + estado);
 // CON SALTO DE LINEA \n
 JOptionPane.showMessageDialog(null, "El estudiante es: " + nombre + ", tiene " + edad + " años, su promedio es " + promedio + ", \n" + "su salario es " + salario + ", su sexo es " + sexo + " y su estado civil es " + estado + "\n" + "Gracias por usar el programa");

        
     }
 }