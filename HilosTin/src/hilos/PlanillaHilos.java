package hilos;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class PlanillaHilos implements Planilla {
    @Override
    public Double calcularTotal(List<Empleado> empleados) {
        List<EmpleadoThread> hilos = new ArrayList<>();
        for (Empleado e : empleados) {
            hilos.add(new EmpleadoThread(e));
        }

        ExecutorService executor = Executors.newFixedThreadPool(empleados.size());
        for (EmpleadoThread h : hilos) {
            executor.execute(h);
        }
        executor.shutdown();
        try {
            executor.awaitTermination(1, TimeUnit.MINUTES); // espera a que terminen todos
        } catch (InterruptedException ex) {
            System.out.println(ex);
        }

        Double total = 0.0;
        for (EmpleadoThread h : hilos) {
            total = total + h.getSueldo();
        }
        return total;
    }
}
