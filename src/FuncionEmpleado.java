import java.math.BigDecimal;
import java.time.LocalDate;

public class FuncionEmpleado {
    private final int id;
    private final int numeroEmpleado;
    private final TipoFuncion tipo;
    private final LocalDate inicio;
    private final LocalDate fin;
    private final BigDecimal limiteDevolucion;
    private final String numeroAcreditacion;
    private final LocalDate caducidadAcreditacion;
    private final BigDecimal presupuestoCompras;
    private final Integer nivelAutorizacion;

    public FuncionEmpleado(int id, int numeroEmpleado, TipoFuncion tipo,
                           LocalDate inicio, LocalDate fin,
                           BigDecimal limiteDevolucion,
                           String numeroAcreditacion,
                           LocalDate caducidadAcreditacion,
                           BigDecimal presupuestoCompras,
                           Integer nivelAutorizacion) {
        this.id = id;
        this.numeroEmpleado = numeroEmpleado;
        this.tipo = tipo;
        this.inicio = inicio;
        this.fin = fin;
        this.limiteDevolucion = limiteDevolucion;
        this.numeroAcreditacion = numeroAcreditacion;
        this.caducidadAcreditacion = caducidadAcreditacion;
        this.presupuestoCompras = presupuestoCompras;
        this.nivelAutorizacion = nivelAutorizacion;
    }

    public int getId() { return id; }
    public int getNumeroEmpleado() { return numeroEmpleado; }
    public TipoFuncion getTipo() { return tipo; }
    public LocalDate getInicio() { return inicio; }
    public LocalDate getFin() { return fin; }
    public BigDecimal getLimiteDevolucion() { return limiteDevolucion; }
    public String getNumeroAcreditacion() { return numeroAcreditacion; }
    public LocalDate getCaducidadAcreditacion() { return caducidadAcreditacion; }
    public BigDecimal getPresupuestoCompras() { return presupuestoCompras; }
    public Integer getNivelAutorizacion() { return nivelAutorizacion; }

    public FuncionEmpleado conFin(LocalDate nuevaFin) {
        return new FuncionEmpleado(id, numeroEmpleado, tipo, inicio, nuevaFin,
                limiteDevolucion, numeroAcreditacion,
                caducidadAcreditacion, presupuestoCompras,
                nivelAutorizacion);
    }
}
