package hilos;

public class EmpleadoThread extends Thread {
    private Empleado empleado;
    private Double sueldo;

    public EmpleadoThread(Empleado empleado) {
        this.empleado = empleado;
    }

    @Override
    public void run() {
        sueldo = empleado.calcularSueldo();
    }

    public Double getSueldo() {
        return sueldo;
    }
}
