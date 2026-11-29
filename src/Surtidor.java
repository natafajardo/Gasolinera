public class Surtidor {

    private final String codigoEquipo;
    private final String codigoEstacion;
    private final int numeroVisible;
    private final String combustible;
    private final String estadoServicio;

    public Surtidor(String codigoEquipo, String codigoEstacion,
                    int numeroVisible, String combustible,
                    String estadoServicio) {
        this.codigoEquipo = codigoEquipo;
        this.codigoEstacion = codigoEstacion;
        this.numeroVisible = numeroVisible;
        this.combustible = combustible;
        this.estadoServicio = estadoServicio;
    }

    public String getCodigoEquipo() {
        return codigoEquipo;
    }

    public String getCodigoEstacion() {
        return codigoEstacion;
    }

    public int getNumeroVisible() {
        return numeroVisible;
    }

    public String getCombustible() {
        return combustible;
    }

    public String getEstadoServicio() {
        return estadoServicio;
    }
}
