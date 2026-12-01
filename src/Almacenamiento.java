import java.io.IOException;
import java.util.List;

public interface Almacenamiento {

    List<Cliente> cargarClientes() throws IOException;

    void guardarClientes(List<Cliente> clientes) throws IOException;

    List<Pago> cargarPagos() throws IOException;

    void guardarPagos(List<Pago> pagos) throws IOException;

    default List<TarjetaFidelizacion> cargarTarjetas() throws IOException {
        return new java.util.ArrayList<>();
    }

    default void guardarTarjetas(List<TarjetaFidelizacion> tarjetas)
            throws IOException {
        throw new UnsupportedOperationException(
                "Este almacenamiento no admite tarjetas.");
    }

    default EstacionesDatos cargarEstaciones() throws IOException {
        return new EstacionesDatos(
                new java.util.ArrayList<>(),
                new java.util.ArrayList<>(),
                new java.util.ArrayList<>());
    }

    default void guardarEstaciones(EstacionesDatos datos)
            throws IOException {
        throw new UnsupportedOperationException(
                "Este almacenamiento no admite estaciones.");
    }

    default EmpleadosDatos cargarEmpleados() throws IOException {
        return new EmpleadosDatos(new java.util.ArrayList<>(),
                new java.util.ArrayList<>());
    }

    default void guardarEmpleados(EmpleadosDatos datos) throws IOException {
        throw new UnsupportedOperationException(
                "Este almacenamiento no admite empleados.");
    }
}
