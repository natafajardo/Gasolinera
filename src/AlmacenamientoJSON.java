import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AlmacenamientoJSON implements Almacenamiento {

    private final Path archivoClientes;
    private final Path archivoPagos;
    private final Path archivoEstaciones;
    private final Path archivoEmpleados;
    private final Path archivoTarjetas;

    public AlmacenamientoJSON(Path carpeta) {
        this.archivoClientes = carpeta.resolve("clientes.json");
        this.archivoPagos = carpeta.resolve("pagos.json");
        this.archivoEstaciones = carpeta.resolve("estaciones.json");
        this.archivoEmpleados = carpeta.resolve("empleados.json");
        this.archivoTarjetas = carpeta.resolve("tarjetas.json");
    }

    @Override
    public List<Cliente> cargarClientes() throws IOException {

        if (!Files.exists(archivoClientes)) {
            return new ArrayList<>();
        }

        String contenido = Files.readString(
                archivoClientes,
                StandardCharsets.UTF_8
        );

        if (contenido.trim().isEmpty()) {
            throw new IOException("El archivo de clientes está vacío.");
        }

        return JsonTraductor.jsonAClientes(contenido);
    }

    @Override
    public void guardarClientes(List<Cliente> clientes) throws IOException {

        crearCarpetaSiNoExiste();

        String json = JsonTraductor.clientesAJson(clientes);

        Files.writeString(
                archivoClientes,
                json,
                StandardCharsets.UTF_8
        );
    }

    @Override
    public List<Pago> cargarPagos() throws IOException {

        if (!Files.exists(archivoPagos)) {
            return new ArrayList<>();
        }

        String contenido = Files.readString(
                archivoPagos,
                StandardCharsets.UTF_8
        );

        if (contenido.trim().isEmpty()) {
            throw new IOException("El archivo de pagos está vacío.");
        }

        return JsonTraductor.jsonAPagos(contenido);
    }

    @Override
    public void guardarPagos(List<Pago> pagos) throws IOException {

        crearCarpetaSiNoExiste();

        String json = JsonTraductor.pagosAJson(pagos);

        Files.writeString(
                archivoPagos,
                json,
                StandardCharsets.UTF_8
        );
    }

    @Override
    public List<TarjetaFidelizacion> cargarTarjetas() throws IOException {
        if (!Files.exists(archivoTarjetas)) {
            return new ArrayList<>();
        }
        String contenido = Files.readString(archivoTarjetas, StandardCharsets.UTF_8);
        if (contenido.trim().isEmpty()) {
            throw new IOException("El archivo de tarjetas está vacío.");
        }
        return JsonTraductor.jsonATarjetas(contenido);
    }

    @Override
    public void guardarTarjetas(List<TarjetaFidelizacion> tarjetas)
            throws IOException {
        crearCarpetaSiNoExiste();
        Files.writeString(archivoTarjetas,
                JsonTraductor.tarjetasAJson(tarjetas), StandardCharsets.UTF_8);
    }

    @Override
    public EstacionesDatos cargarEstaciones() throws IOException {

        if (!Files.exists(archivoEstaciones)) {
            return new EstacionesDatos(
                    new ArrayList<>(),
                    new ArrayList<>(),
                    new ArrayList<>());
        }

        String contenido = Files.readString(
                archivoEstaciones,
                StandardCharsets.UTF_8);

        if (contenido.trim().isEmpty()) {
            throw new IOException("El archivo de estaciones está vacío.");
        }

        return JsonTraductor.jsonAEstaciones(contenido);
    }

    @Override
    public void guardarEstaciones(EstacionesDatos datos)
            throws IOException {

        crearCarpetaSiNoExiste();

        String json = JsonTraductor.estacionesAJson(datos);

        Files.writeString(
                archivoEstaciones,
                json,
                StandardCharsets.UTF_8);
    }

    private void crearCarpetaSiNoExiste() throws IOException {

        Path carpeta = archivoClientes.getParent();

        if (carpeta != null) {
            Files.createDirectories(carpeta);
        }
    }

    public Path getArchivoClientes() {
        return archivoClientes;
    }

    public Path getArchivoPagos() {
        return archivoPagos;
    }

    public Path getArchivoEstaciones() {
        return archivoEstaciones;
    }

    @Override
    public EmpleadosDatos cargarEmpleados() throws IOException {
        if (!Files.exists(archivoEmpleados)) {
            return new EmpleadosDatos(new ArrayList<>(), new ArrayList<>());
        }
        String contenido = Files.readString(archivoEmpleados, StandardCharsets.UTF_8);
        if (contenido.trim().isEmpty()) {
            throw new IOException("El archivo de empleados está vacío.");
        }
        return JsonTraductor.jsonAEmpleados(contenido);
    }

    @Override
    public void guardarEmpleados(EmpleadosDatos datos) throws IOException {
        crearCarpetaSiNoExiste();
        Files.writeString(archivoEmpleados,
                JsonTraductor.empleadosAJson(datos), StandardCharsets.UTF_8);
    }
}
