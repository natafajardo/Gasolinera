import java.time.LocalDate;

public class TarjetaFidelizacion {
    private final String numero;
    private final LocalDate fechaEmision;
    private final LocalDate fechaAsignacion;
    private final Integer idCliente;

    public TarjetaFidelizacion(String numero, LocalDate fechaEmision,
                               LocalDate fechaAsignacion, Integer idCliente) {
        this.numero = numero;
        this.fechaEmision = fechaEmision;
        this.fechaAsignacion = fechaAsignacion;
        this.idCliente = idCliente;
    }

    public String getNumero() {
        return numero;
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }

    public LocalDate getFechaAsignacion() {
        return fechaAsignacion;
    }

    public Integer getIdCliente() {
        return idCliente;
    }

    public boolean estaAsignada() {
        return idCliente != null;
    }
}
