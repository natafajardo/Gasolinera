import java.util.ArrayList;
import java.util.List;

public class EstacionesDatos {

    private final List<Estacion> estaciones;
    private final List<FichaFacturacion> fichas;
    private final List<Surtidor> surtidores;

    public EstacionesDatos(List<Estacion> estaciones,
                           List<FichaFacturacion> fichas,
                           List<Surtidor> surtidores) {
        this.estaciones = new ArrayList<>(estaciones);
        this.fichas = new ArrayList<>(fichas);
        this.surtidores = new ArrayList<>(surtidores);
    }

    public List<Estacion> getEstaciones() {
        return new ArrayList<>(estaciones);
    }

    public List<FichaFacturacion> getFichas() {
        return new ArrayList<>(fichas);
    }

    public List<Surtidor> getSurtidores() {
        return new ArrayList<>(surtidores);
    }
}
