import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TarjetaGestor {
    private final Almacenamiento almacenamiento;
    private List<TarjetaFidelizacion> tarjetas;

    public TarjetaGestor(Almacenamiento almacenamiento) {
        this.almacenamiento = almacenamiento;
        try {
            this.tarjetas = almacenamiento.cargarTarjetas();
        } catch (IOException e) {
            throw new RuntimeException("No se pudieron cargar las tarjetas.", e);
        }
    }

    public TarjetaFidelizacion registrar(String numero, LocalDate fechaEmision) {
        numero = numero == null ? "" : numero.trim();
        if (numero.isEmpty()) {
            throw new IllegalArgumentException("El número de tarjeta es obligatorio.");
        }
        if (fechaEmision == null) {
            throw new IllegalArgumentException("La fecha de emisión es obligatoria.");
        }
        if (buscarPorNumero(numero) != null) {
            throw new IllegalArgumentException("El número de tarjeta ya existe.");
        }

        TarjetaFidelizacion tarjeta = new TarjetaFidelizacion(
                numero, fechaEmision, null, null);
        guardarNuevaLista(tarjeta, null);
        return tarjeta;
    }

    public TarjetaFidelizacion asignar(String numero, int idCliente,
                                       ClienteGestor clienteGestor) {
        TarjetaFidelizacion tarjeta = buscarPorNumero(numero);
        if (tarjeta == null) {
            throw new IllegalArgumentException("La tarjeta no existe.");
        }
        if (tarjeta.estaAsignada()) {
            throw new IllegalArgumentException("La tarjeta ya tiene titular.");
        }
        if (clienteGestor.buscarPorId(idCliente) == null) {
            throw new IllegalArgumentException("El cliente no existe.");
        }
        for (TarjetaFidelizacion actual : tarjetas) {
            if (idCliente == (actual.getIdCliente() == null ? -1 : actual.getIdCliente())) {
                throw new IllegalArgumentException("El cliente ya tiene una tarjeta.");
            }
        }

        TarjetaFidelizacion asignada = new TarjetaFidelizacion(
                tarjeta.getNumero(), tarjeta.getFechaEmision(),
                LocalDate.now(), idCliente);
        guardarNuevaLista(asignada, tarjeta);
        return asignada;
    }

    public List<TarjetaFidelizacion> listar() {
        return new ArrayList<>(tarjetas);
    }

    public TarjetaFidelizacion buscarPorNumero(String numero) {
        for (TarjetaFidelizacion tarjeta : tarjetas) {
            if (tarjeta.getNumero().equalsIgnoreCase(numero)) {
                return tarjeta;
            }
        }
        return null;
    }

    private void guardarNuevaLista(TarjetaFidelizacion nueva,
                                   TarjetaFidelizacion sustituir) {
        List<TarjetaFidelizacion> nuevaLista = new ArrayList<>(tarjetas);
        if (sustituir != null) {
            nuevaLista.remove(sustituir);
        }
        nuevaLista.add(nueva);
        try {
            almacenamiento.guardarTarjetas(nuevaLista);
        } catch (IOException e) {
            throw new RuntimeException("No se pudieron guardar las tarjetas.", e);
        }
        tarjetas = nuevaLista;
    }
}
