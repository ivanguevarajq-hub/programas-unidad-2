package hilos;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrincipalEmpleados {

    // Lee un numero aceptando punto o coma como separador decimal
    private static double leerNumero(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("  Valor invalido, intente de nuevo.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Empleado> empleados = new ArrayList<>();

        int cantidad = (int) leerNumero(sc, "Cuantos empleados desea ingresar? ");
        for (int i = 1; i <= cantidad; i++) {
            System.out.println("Empleado " + i + ":");
            System.out.print("  Nombre: ");
            String nombre = sc.nextLine().trim();
            double horas = leerNumero(sc, "  Horas trabajadas: ");
            double pago = leerNumero(sc, "  Pago por hora (S/): ");
            empleados.add(new Empleado(nombre, horas, pago));
        }
        System.out.println();

        long tiempo;
        Double total;
        long inicialTime;

        Planilla planillaNormal = new PlanillaNormal();
        Planilla planillaHilos = new PlanillaHilos();

        System.out.println("Procesamiento Normal:");
        inicialTime = System.nanoTime();
        total = planillaNormal.calcularTotal(empleados);
        tiempo = System.nanoTime() - inicialTime;
        System.out.println("\tPlanillaNormal: total = S/ " + total
                + " calculado en: " + tiempo + " nanosegundos\n");

        System.out.println("Procesamiento con Hilos:");
        inicialTime = System.nanoTime();
        total = planillaHilos.calcularTotal(empleados);
        tiempo = System.nanoTime() - inicialTime;
        System.out.println("\tPlanillaHilos: total = S/ " + total
                + " calculado en: " + tiempo + " nanosegundos\n");
    }
}
