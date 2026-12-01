import java.math.BigDecimal;

public class LineaTicket {

    private final Producto producto;
    private final BigDecimal cantidad;
    private final BigDecimal importe;

    public LineaTicket(Producto producto, BigDecimal cantidad) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto es obligatorio.");
        }
        if (producto.getEstado() != EstadoProducto.ACTIVO) {
            throw new IllegalArgumentException(
                    "No se puede vender un producto retirado.");
        }
        producto.calcularImporte(cantidad);
        this.producto = producto;
        this.cantidad = cantidad;
        this.importe = producto.calcularImporte(cantidad);
    }

    public Producto getProducto() {
        return producto;
    }

    public BigDecimal getCantidad() {
        return cantidad;
    }

    public BigDecimal getImporte() {
        return importe;
    }
}
