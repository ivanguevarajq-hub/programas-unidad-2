package hilos;

import java.util.List;

public class PlanillaNormal implements Planilla {
    @Override
    public Double calcularTotal(List<Empleado> empleados) {
        Double total = 0.0;
        for (Empleado e : empleados) {
            total = total + e.calcularSueldo(); // uno tras otro
        }
        return total;
    }
}
