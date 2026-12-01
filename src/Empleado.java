import java.time.LocalDate;

public class Empleado {
    private final int numeroInterno;
    private final String documentoIdentidad;
    private final String nombre;
    private final String contacto;
    private final LocalDate fechaIncorporacion;
    private final String codigoEstacion;
    private final Integer numeroSupervisor;

    public Empleado(int numeroInterno, String documentoIdentidad,
                    String nombre, String contacto,
                    LocalDate fechaIncorporacion, String codigoEstacion,
                    Integer numeroSupervisor) {
        this.numeroInterno = numeroInterno;
        this.documentoIdentidad = documentoIdentidad;
        this.nombre = nombre;
        this.contacto = contacto;
        this.fechaIncorporacion = fechaIncorporacion;
        this.codigoEstacion = codigoEstacion;
        this.numeroSupervisor = numeroSupervisor;
    }

    public int getNumeroInterno() { return numeroInterno; }
    public String getDocumentoIdentidad() { return documentoIdentidad; }
    public String getNombre() { return nombre; }
    public String getContacto() { return contacto; }
    public LocalDate getFechaIncorporacion() { return fechaIncorporacion; }
    public String getCodigoEstacion() { return codigoEstacion; }
    public Integer getNumeroSupervisor() { return numeroSupervisor; }

    public Empleado conSupervisor(Integer nuevoSupervisor) {
        return new Empleado(numeroInterno, documentoIdentidad, nombre,
                contacto, fechaIncorporacion, codigoEstacion, nuevoSupervisor);
    }
}
