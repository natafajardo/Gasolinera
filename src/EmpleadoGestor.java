import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoGestor {
    private final Almacenamiento almacenamiento;
    private final EstacionGestor estacionGestor;
    private List<Empleado> empleados;
    private List<FuncionEmpleado> funciones;

    public EmpleadoGestor(Almacenamiento almacenamiento,
                          EstacionGestor estacionGestor) {
        this.almacenamiento = almacenamiento;
        this.estacionGestor = estacionGestor;
        try {
            EmpleadosDatos datos = almacenamiento.cargarEmpleados();
            empleados = datos.getEmpleados();
            funciones = datos.getFunciones();
        } catch (IOException e) {
            throw new RuntimeException("No se pudieron cargar los empleados.", e);
        }
    }

    public Empleado registrar(int numeroInterno, String documento,
                              String nombre, String contacto,
                              LocalDate incorporacion,
                              String codigoEstacion) {
        obligatorio(documento, "El documento es obligatorio.");
        obligatorio(nombre, "El nombre es obligatorio.");
        obligatorio(contacto, "El contacto es obligatorio.");
        obligatorio(codigoEstacion, "La estación es obligatoria.");
        if (numeroInterno <= 0 || buscar(numeroInterno) != null) {
            throw new IllegalArgumentException("El número interno debe ser único y positivo.");
        }
        for (Empleado empleado : empleados) {
            if (empleado.getDocumentoIdentidad().equalsIgnoreCase(documento.trim())) {
                throw new IllegalArgumentException("El documento ya está registrado.");
            }
        }
        if (incorporacion == null) {
            throw new IllegalArgumentException("La fecha de incorporación es obligatoria.");
        }
        if (estacionGestor.buscarPorCodigo(codigoEstacion.trim()) == null) {
            throw new IllegalArgumentException("La estación no existe.");
        }
        Empleado nuevo = new Empleado(numeroInterno, documento.trim(),
                nombre.trim(), contacto.trim(), incorporacion,
                codigoEstacion.trim(), null);
        List<Empleado> nuevaLista = new ArrayList<>(empleados);
        nuevaLista.add(nuevo);
        guardar(new EmpleadosDatos(nuevaLista, funciones));
        empleados = nuevaLista;
        return nuevo;
    }

    public FuncionEmpleado asignarFuncion(int numeroEmpleado, TipoFuncion tipo,
                                          LocalDate inicio, LocalDate fin,
                                          BigDecimal limite,
                                          String acreditacion,
                                          LocalDate caducidad,
                                          BigDecimal presupuesto,
                                          Integer nivel) {
        Empleado empleado = exigirEmpleado(numeroEmpleado);
        validarFuncion(empleado, tipo, inicio, fin, limite, acreditacion,
                caducidad, presupuesto, nivel);
        for (FuncionEmpleado existente : funciones) {
            if (existente.getNumeroEmpleado() == numeroEmpleado
                    && existente.getTipo() == tipo
                    && seSolapan(existente.getInicio(), existente.getFin(), inicio, fin)) {
                throw new IllegalArgumentException("La función se solapa con otro periodo del mismo tipo.");
            }
        }
        int id = siguienteIdFuncion();
        FuncionEmpleado nueva = new FuncionEmpleado(id, numeroEmpleado, tipo,
                inicio, fin, limite, texto(acreditacion), caducidad,
                presupuesto, nivel);
        List<FuncionEmpleado> nuevaLista = new ArrayList<>(funciones);
        nuevaLista.add(nueva);
        guardar(new EmpleadosDatos(empleados, nuevaLista));
        funciones = nuevaLista;
        return nueva;
    }

    public void retirarFuncion(int id, LocalDate fin) {
        FuncionEmpleado encontrada = buscarFuncion(id);
        if (encontrada == null) throw new IllegalArgumentException("La función no existe.");
        if (encontrada.getFin() != null) throw new IllegalArgumentException("La función ya está retirada.");
        if (fin == null || fin.isBefore(encontrada.getInicio())) {
            throw new IllegalArgumentException("La fecha final no es válida.");
        }
        List<FuncionEmpleado> nuevaLista = new ArrayList<>();
        for (FuncionEmpleado funcion : funciones) {
            nuevaLista.add(funcion.getId() == id ? funcion.conFin(fin) : funcion);
        }
        guardar(new EmpleadosDatos(empleados, nuevaLista));
        funciones = nuevaLista;
    }

    public void asignarSupervisor(int numeroEmpleado, Integer supervisor) {
        Empleado empleado = exigirEmpleado(numeroEmpleado);
        if (supervisor != null) {
            if (supervisor == numeroEmpleado || buscar(supervisor) == null) {
                throw new IllegalArgumentException("El supervisor no es válido.");
            }
            int actual = supervisor;
            List<Integer> visitados = new ArrayList<>();
            while (true) {
                if (actual == numeroEmpleado || visitados.contains(actual)) {
                    throw new IllegalArgumentException("La supervisión formaría un ciclo.");
                }
                visitados.add(actual);
                Empleado superior = buscar(actual);
                if (superior == null || superior.getNumeroSupervisor() == null) break;
                actual = superior.getNumeroSupervisor();
            }
        }
        List<Empleado> nuevaLista = new ArrayList<>();
        for (Empleado actual : empleados) {
            nuevaLista.add(actual.getNumeroInterno() == numeroEmpleado
                    ? empleado.conSupervisor(supervisor) : actual);
        }
        guardar(new EmpleadosDatos(nuevaLista, funciones));
        empleados = nuevaLista;
    }

    public List<Empleado> listar() { return new ArrayList<>(empleados); }
    public List<FuncionEmpleado> listarFunciones(int numeroEmpleado) {
        List<FuncionEmpleado> resultado = new ArrayList<>();
        for (FuncionEmpleado funcion : funciones) {
            if (funcion.getNumeroEmpleado() == numeroEmpleado) resultado.add(funcion);
        }
        return resultado;
    }
    public Empleado buscar(int numero) {
        for (Empleado empleado : empleados) if (empleado.getNumeroInterno() == numero) return empleado;
        return null;
    }
    public FuncionEmpleado buscarFuncion(int id) {
        for (FuncionEmpleado funcion : funciones) if (funcion.getId() == id) return funcion;
        return null;
    }

    private void validarFuncion(Empleado empleado, TipoFuncion tipo, LocalDate inicio,
                                LocalDate fin, BigDecimal limite, String acreditacion,
                                LocalDate caducidad, BigDecimal presupuesto, Integer nivel) {
        if (tipo == null || inicio == null || (fin != null && fin.isBefore(inicio))) {
            throw new IllegalArgumentException("El periodo de función no es válido.");
        }
        if (inicio.isBefore(empleado.getFechaIncorporacion())) {
            throw new IllegalArgumentException("La función empieza antes de la incorporación.");
        }
        if (tipo == TipoFuncion.CAJERO && (limite == null || limite.signum() < 0)) {
            throw new IllegalArgumentException("El límite de devolución es obligatorio.");
        }
        if (tipo == TipoFuncion.EXPENDEDOR && (texto(acreditacion).isEmpty() || caducidad == null)) {
            throw new IllegalArgumentException("La acreditación del expendedor es obligatoria.");
        }
        if (tipo == TipoFuncion.RESPONSABLE_TIENDA && (presupuesto == null || presupuesto.signum() < 0)) {
            throw new IllegalArgumentException("El presupuesto de compras es obligatorio.");
        }
        if (tipo == TipoFuncion.JEFE && (nivel == null || nivel <= 0)) {
            throw new IllegalArgumentException("El nivel de autorización es obligatorio.");
        }
    }
    private boolean seSolapan(LocalDate i1, LocalDate f1, LocalDate i2, LocalDate f2) {
        return (f1 == null || !f1.isBefore(i2)) && (f2 == null || !f2.isBefore(i1));
    }
    private int siguienteIdFuncion() { int mayor = 0; for (FuncionEmpleado f : funciones) if (f.getId() > mayor) mayor = f.getId(); return mayor + 1; }
    private Empleado exigirEmpleado(int numero) { Empleado e = buscar(numero); if (e == null) throw new IllegalArgumentException("El empleado no existe."); return e; }
    private String obligatorio(String texto, String mensaje) { if (texto == null || texto.trim().isEmpty()) throw new IllegalArgumentException(mensaje); return texto.trim(); }
    private String texto(String texto) { return texto == null ? "" : texto.trim(); }
    private void guardar(EmpleadosDatos datos) { try { almacenamiento.guardarEmpleados(datos); } catch (IOException e) { throw new RuntimeException("No se pudieron guardar los empleados.", e); } }
}
