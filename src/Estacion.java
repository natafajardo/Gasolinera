import java.time.LocalDate;

public class Estacion {

    private final String codigo;
    private final String nombreComercial;
    private final String direccion;
    private final String telefono;
    private final LocalDate fechaApertura;

    public Estacion(String codigo, String nombreComercial,
                    String direccion, String telefono,
                    LocalDate fechaApertura) {
        this.codigo = codigo;
        this.nombreComercial = nombreComercial;
        this.direccion = direccion;
        this.telefono = telefono;
        this.fechaApertura = fechaApertura;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombreComercial() {
        return nombreComercial;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public LocalDate getFechaApertura() {
        return fechaApertura;
    }
}
