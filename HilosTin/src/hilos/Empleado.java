package hilos;

public class Empleado {
    private String nombre;
    private double horasTrabajadas;
    private double pagoPorHora;

    public Empleado(String nombre, double horasTrabajadas, double pagoPorHora) {
        this.nombre = nombre;
        this.horasTrabajadas = horasTrabajadas;
        this.pagoPorHora = pagoPorHora;
    }

    public String getNombre() {
        return nombre;
    }

    // Calcula el sueldo = horas trabajadas * pago por hora
    public Double calcularSueldo() {
        long tiempoInicial = System.nanoTime();
        double sueldo = horasTrabajadas * pagoPorHora;
        this.simularProceso(3); // simula un proceso pesado (3 segundos)
        long tiempoProcesamiento = System.nanoTime() - tiempoInicial;

        System.out.println("\tSueldo de " + nombre + " = S/ " + sueldo
                + " (" + horasTrabajadas + " h x S/ " + pagoPorHora + ")"
                + " --- Calculado en " + tiempoProcesamiento + " nanosegundos");
        return sueldo;
    }

    public void simularProceso(int segundos) {
        try {
            Thread.sleep(segundos * 1000);
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
