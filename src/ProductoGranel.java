import java.math.BigDecimal;

public class ProductoGranel extends Producto {

    private final int precisionPesada;

    public ProductoGranel(String referencia, String descripcion,
                          BigDecimal precioVigente, EstadoProducto estado,
                          int precisionPesada) {
        super(referencia, descripcion, precioVigente, estado);
        if (precisionPesada < 1 || precisionPesada > 6) {
            throw new IllegalArgumentException(
                    "La precisión de pesada debe estar entre uno y seis decimales.");
        }
        this.precisionPesada = precisionPesada;
    }

    @Override
    public String getModalidad() {
        return "GRANEL";
    }

    @Override
    protected void validarCantidad(BigDecimal cantidad) {
        if (cantidad == null || cantidad.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad a granel debe ser mayor que cero.");
        }
        if (cantidad.scale() > precisionPesada) {
            throw new IllegalArgumentException(
                    "La cantidad supera la precisión de pesada permitida.");
        }
    }

    @Override
    public String getDetalleModalidad() {
        return precisionPesada + " decimales de precisión";
    }

    public int getPrecisionPesada() {
        return precisionPesada;
    }
}
