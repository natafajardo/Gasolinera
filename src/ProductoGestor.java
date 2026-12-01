import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProductoGestor {

    private final List<Producto> productos = new ArrayList<>();

    public void registrar(Producto producto) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto es obligatorio.");
        }
        if (buscarPorReferencia(producto.getReferencia()) != null) {
            throw new IllegalArgumentException(
                    "La referencia comercial ya está registrada.");
        }
        productos.add(producto);
    }

    public Producto buscarPorReferencia(String referencia) {
        if (referencia == null) {
            return null;
        }
        for (Producto producto : productos) {
            if (producto.getReferencia().equals(referencia.trim())) {
                return producto;
            }
        }
        return null;
    }

    public List<Producto> listar() {
        return Collections.unmodifiableList(productos);
    }
}
