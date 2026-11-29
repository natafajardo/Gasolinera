public class FichaFacturacion {

    private final String codigo;
    private final String codigoEstacion;
    private final String serieTickets;
    private final int siguienteNumero;
    private final String textoPie;

    public FichaFacturacion(String codigo, String codigoEstacion,
                            String serieTickets, int siguienteNumero,
                            String textoPie) {
        this.codigo = codigo;
        this.codigoEstacion = codigoEstacion;
        this.serieTickets = serieTickets;
        this.siguienteNumero = siguienteNumero;
        this.textoPie = textoPie;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getCodigoEstacion() {
        return codigoEstacion;
    }

    public String getSerieTickets() {
        return serieTickets;
    }

    public int getSiguienteNumero() {
        return siguienteNumero;
    }

    public String getTextoPie() {
        return textoPie;
    }
}
