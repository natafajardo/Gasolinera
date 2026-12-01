import java.math.BigDecimal;
import java.math.RoundingMode;

public abstract class Producto {

    public static final int ESCALA_MONETARIA = 2;

    private final String referencia;
    private final String descripcion;
    private final BigDecimal precioVigente;
    private final EstadoProducto estado;

    protected Producto(String referencia, String descripcion,
                       BigDecimal precioVigente, EstadoProducto estado) {
        this.referencia = textoObligatorio(referencia, "La referencia es obligatoria.");
        this.descripcion = textoObligatorio(descripcion, "La descripción es obligatoria.");
        this.precioVigente = precioMonetarioValido(precioVigente);
        if (estado == null) {
            throw new IllegalArgumentException("El estado es obligatorio.");
        }
        this.estado = estado;
    }

    public abstract String getModalidad();

    protected abstract void validarCantidad(BigDecimal cantidad);

    public abstract String getDetalleModalidad();

    public BigDecimal calcularImporte(BigDecimal cantidad) {
        validarCantidad(cantidad);
        return precioVigente.multiply(cantidad)
                .setScale(ESCALA_MONETARIA, RoundingMode.HALF_UP);
    }

    protected static String textoObligatorio(String texto, String mensaje) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException(mensaje);
        }
        return texto.trim();
    }

    private static BigDecimal precioMonetarioValido(BigDecimal precio) {
        if (precio == null || precio.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que cero.");
        }
        if (precio.scale() > ESCALA_MONETARIA) {
            throw new IllegalArgumentException("El precio puede tener como máximo dos decimales.");
        }
        return precio.setScale(ESCALA_MONETARIA, RoundingMode.UNNECESSARY);
    }

    public String getReferencia() {
        return referencia;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public BigDecimal getPrecioVigente() {
        return precioVigente;
    }

    public EstadoProducto getEstado() {
        return estado;
    }
}
