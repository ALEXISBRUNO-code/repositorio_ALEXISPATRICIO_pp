
package Programa;

import java.util.Scanner;

public class programa02 {
    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);

        // Entrada de datos
        System.out.print("Ingrese el nombre del empleado: ");
        String nombre = lectura.nextLine();

        System.out.print("Ingrese las horas trabajadas: ");
        int horasTrabajadas = lectura.nextInt();

        System.out.print("Ingrese la tarifa por hora: ");
        double tarifaHora = lectura.nextDouble();

        // Cálculos
        double sueldoBruto = horasTrabajadas * tarifaHora;
        double descuento = sueldoBruto * 0.13;
        double sueldoNeto = sueldoBruto - descuento;

        // Resultados
        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Empleado: " + nombre);
        System.out.println("Sueldo Bruto: " + sueldoBruto);
        System.out.println("Descuento ONP (13%): " + descuento);
        System.out.println("Sueldo Neto: " + sueldoNeto);
    }
}