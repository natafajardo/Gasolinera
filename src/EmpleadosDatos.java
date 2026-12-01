import java.util.ArrayList;
import java.util.List;

public class EmpleadosDatos {
    private final List<Empleado> empleados;
    private final List<FuncionEmpleado> funciones;

    public EmpleadosDatos(List<Empleado> empleados,
                          List<FuncionEmpleado> funciones) {
        this.empleados = new ArrayList<>(empleados);
        this.funciones = new ArrayList<>(funciones);
    }

    public List<Empleado> getEmpleados() { return new ArrayList<>(empleados); }
    public List<FuncionEmpleado> getFunciones() { return new ArrayList<>(funciones); }
}
