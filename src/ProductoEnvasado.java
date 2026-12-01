import java.math.BigDecimal;

public class ProductoEnvasado extends Producto {

    private final String formatoEnvase;

    public ProductoEnvasado(String referencia, String descripcion,
                            BigDecimal precioVigente, EstadoProducto estado,
                            String formatoEnvase) {
        super(referencia, descripcion, precioVigente, estado);
        this.formatoEnvase = textoObligatorio(
                formatoEnvase, "El formato de envase es obligatorio.");
    }

    @Override
    public String getModalidad() {
        return "ENVASADO";
    }

    @Override
    protected void validarCantidad(BigDecimal cantidad) {
        if (cantidad == null || cantidad.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad envasada debe ser mayor que cero.");
        }
        if (cantidad.stripTrailingZeros().scale() > 0) {
            throw new IllegalArgumentException(
                    "Un producto envasado solo admite unidades enteras.");
        }
    }

    @Override
    public String getDetalleModalidad() {
        return formatoEnvase;
    }

    public String getFormatoEnvase() {
        return formatoEnvase;
    }
}
