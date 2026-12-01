import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class Menu {

    private final Scanner scanner;
    private final ClienteGestor clienteGestor;
    private final TarjetaGestor tarjetaGestor;
    private final PagoGestor pagoGestor;
    private final EstacionGestor estacionGestor;
    private final EmpleadoGestor empleadoGestor;

    private static final DateTimeFormatter
            FORMATO_FECHA =
            DateTimeFormatter
                    .ofPattern("dd/MM/uuuu")
                    .withResolverStyle(
                            ResolverStyle.STRICT);

    public Menu(
            ClienteGestor clienteGestor,
            TarjetaGestor tarjetaGestor,
            PagoGestor pagoGestor,
            EstacionGestor estacionGestor,
            EmpleadoGestor empleadoGestor) {

        this.scanner =
                new Scanner(System.in);

        this.clienteGestor =
                clienteGestor;

        this.tarjetaGestor = tarjetaGestor;

        this.pagoGestor =
                pagoGestor;

        this.estacionGestor =
                estacionGestor;

        this.empleadoGestor = empleadoGestor;
    }

    public void iniciar() {

        int opcion;

        do {

            mostrarMenu();

            opcion =
                    leerEntero(
                            "Opción: ");

            switch (opcion) {

                case 1:
                    registrarCliente();
                    break;

                case 2:
                    listarClientes();
                    break;

                case 3:
                    buscarClientes();
                    break;

                case 13:
                    registrarTarjeta();
                    break;

                case 14:
                    asignarTarjeta();
                    break;

                case 15:
                    listarTarjetas();
                    break;

                case 16:
                    registrarPagoAnonimo();
                    break;

                case 4:
                    registrarPago();
                    break;

                case 5:
                    listarPagos();
                    break;

                case 6:
                    registrarEstacion();
                    break;

                case 7:
                    listarEstaciones();
                    break;

                case 8:
                    cambiarEstadoSurtidor();
                    break;

                case 9:
                    retirarSurtidor();
                    break;

                case 10:
                    registrarEmpleado();
                    break;

                case 11:
                    listarEmpleados();
                    break;

                case 12:
                    asignarSupervisor();
                    break;

                case 0:
                    System.out.println(
                            "Hasta pronto.");
                    break;

                default:
                    System.out.println(
                            "Opción no válida.");
            }

            System.out.println();

        } while (opcion != 0);
    }

    private void mostrarMenu() {

        System.out.println(
                "====================================");

        System.out.println(
                "       GESTIÓN DE GASOLINERA");

        System.out.println(
                "====================================");

        System.out.println(
                "1. Dar de alta un cliente");

        System.out.println(
                "2. Listar clientes");

        System.out.println(
                "3. Buscar clientes");

        System.out.println(
                "13. Registrar tarjeta de fidelización");

        System.out.println(
                "14. Asignar tarjeta a cliente");

        System.out.println(
                "15. Listar tarjetas");

        System.out.println(
                "16. Procesar compra sin cliente");

        System.out.println(
                "4. Procesar un pago de repostaje");

        System.out.println(
                "5. Consultar pagos");

        System.out.println(
                "6. Dar de alta estación, ficha y surtidores");

        System.out.println(
                "7. Listar estaciones y surtidores");

        System.out.println(
                "8. Cambiar estado de surtidor");

        System.out.println(
                "9. Retirar surtidor");

        System.out.println(
                "10. Dar de alta un empleado");

        System.out.println(
                "11. Listar empleados y funciones");

        System.out.println(
                "12. Asignar supervisor");

        System.out.println(
                "0. Salir");

        System.out.println(
                "====================================");
    }

    private void registrarCliente() {

        System.out.println(
                "--- DAR DE ALTA CLIENTE ---");

        String codigo = leerTextoObligatorio("Código de cliente: ");

        String nombre =
                leerTextoObligatorio(
                        "Nombre: ");

        String telefono =
                leerTextoObligatorio(
                        "Teléfono: ");

        String correo = leerTextoOpcional("Correo (Enter para omitir): ");

        String matricula =
                leerTextoObligatorio(
                        "Matrícula: ");

        try {

            Cliente cliente =
                    clienteGestor.registrar(
                            codigo,
                            nombre,
                            telefono,
                            correo,
                            matricula);

            System.out.println(
                    "Cliente registrado correctamente.");

            System.out.println(
                    "ID asignado: "
                            + cliente.getId());

        } catch (RuntimeException e) {

            System.out.println(
                    "No se pudo registrar el cliente: "
                            + e.getMessage());
        }
    }

    private void listarClientes() {

        System.out.println(
                "--- LISTADO DE CLIENTES ---");

        List<Cliente> clientes =
                clienteGestor.listar();

        mostrarClientes(clientes);
    }

    private void buscarClientes() {

        System.out.println(
                "--- BUSCAR CLIENTES ---");

        String texto =
                leerTextoObligatorio(
                        "Texto que buscar: ");

        List<Cliente> clientes =
                clienteGestor.buscar(texto);

        mostrarClientes(clientes);
    }

    private void mostrarClientes(
            List<Cliente> clientes) {

        if (clientes.isEmpty()) {

            System.out.println(
                    "No se han encontrado clientes.");

            return;
        }

        System.out.printf(
                "%-5s %-20s %-15s %-12s%n",
                "ID",
                "NOMBRE",
                "TELÉFONO",
                "MATRÍCULA");

        System.out.println(
                "------------------------------------------------");

        for (Cliente cliente : clientes) {

            System.out.printf(
                    "%-5d %-20s %-15s %-12s%n",
                    cliente.getId(),
                    cliente.getNombre(),
                    cliente.getTelefono(),
                    cliente.getMatricula());
        }
    }

    private void registrarTarjeta() {
        String numero = leerTextoObligatorio("Número de tarjeta: ");
        try {
            tarjetaGestor.registrar(numero, leerFecha());
            System.out.println("Tarjeta registrada sin titular.");
        } catch (RuntimeException e) {
            System.out.println("No se pudo registrar la tarjeta: " + e.getMessage());
        }
    }

    private void asignarTarjeta() {
        String numero = leerTextoObligatorio("Número de tarjeta: ");
        int idCliente = leerEntero("ID del cliente: ");
        try {
            tarjetaGestor.asignar(numero, idCliente, clienteGestor);
            System.out.println("Tarjeta asignada correctamente.");
        } catch (RuntimeException e) {
            System.out.println("No se pudo asignar la tarjeta: " + e.getMessage());
        }
    }

    private void listarTarjetas() {
        System.out.println("--- TARJETAS ---");
        for (TarjetaFidelizacion tarjeta : tarjetaGestor.listar()) {
            String titular = tarjeta.getIdCliente() == null
                    ? "sin titular"
                    : String.valueOf(tarjeta.getIdCliente());
            System.out.println(tarjeta.getNumero() + " - " + titular);
        }
    }

    private void registrarPagoAnonimo() {
        LocalDate fecha = leerFecha();
        BigDecimal importe = leerDecimalPositivo("Importe (€): ");
        BigDecimal litros = leerDecimalPositivo("Litros: ");
        String combustible = leerTextoObligatorio("Combustible: ");
        try {
            pagoGestor.registrar(null, fecha, importe, litros, combustible);
            System.out.println("Compra anónima registrada correctamente.");
        } catch (RuntimeException e) {
            System.out.println("No se pudo registrar la compra: " + e.getMessage());
        }
    }

    private void registrarPago() {

        System.out.println(
                "--- PROCESAR PAGO DE REPOSTAJE ---");

        List<Cliente> clientes =
                clienteGestor.listar();

        if (clientes.isEmpty()) {

            System.out.println(
                    "No hay clientes registrados.");

            System.out.println(
                    "Registra primero un cliente.");

            return;
        }

        mostrarClientes(clientes);

        int idCliente;

        while (true) {

            idCliente =
                    leerEntero(
                            "ID del cliente: ");

            if (idCliente <= 0) {

                System.out.println(
                        "El ID debe ser positivo.");

                continue;
            }

            Cliente cliente =
                    clienteGestor.buscarPorId(
                            idCliente);

            if (cliente == null) {

                System.out.println(
                        "No existe un cliente con "
                                + "ese identificador.");

                return;
            }

            break;
        }

        LocalDate fecha =
                leerFecha();

        BigDecimal importe =
                leerDecimalPositivo(
                        "Importe (€): ");

        BigDecimal litros =
                leerDecimalPositivo(
                        "Litros: ");

        String combustible =
                leerTextoObligatorio(
                        "Combustible: ");

        try {

            Pago pago =
                    pagoGestor.registrar(
                            idCliente,
                            fecha,
                            importe,
                            litros,
                            combustible);

            Cliente cliente =
                    clienteGestor.buscarPorId(
                            idCliente);

            System.out.println();

            System.out.println(
                    "Pago "
                            + pago.getId()
                            + " registrado para "
                            + cliente.getNombre()
                            + ": "
                            + pago.getImporte()
                            .toPlainString()
                            + " €.");

        } catch (RuntimeException e) {

            System.out.println(
                    "No se pudo registrar el pago: "
                            + e.getMessage());
        }
    }

    private void listarPagos() {

        System.out.println(
                "--- CONSULTA DE PAGOS ---");

        List<Pago> pagos =
                pagoGestor.listar();

        if (pagos.isEmpty()) {

            System.out.println(
                    "No hay pagos registrados.");

            return;
        }

        System.out.printf(
                "%-5s %-20s %-12s %-12s %-12s %-15s%n",
                "ID",
                "CLIENTE",
                "FECHA",
                "IMPORTE",
                "LITROS",
                "COMBUSTIBLE");

        System.out.println(
                "--------------------------------------------------------------------------");

        for (Pago pago : pagos) {

            Cliente cliente = pago.getIdCliente() == null ? null
                    : clienteGestor.buscarPorId(pago.getIdCliente());

            String nombreCliente;

            if (cliente != null) {

                nombreCliente =
                        cliente.getNombre();

            } else {

                nombreCliente =
                        "Desconocido";
            }

            System.out.printf(
                    "%-5d %-20s %-12s %-12.2f %-12.2f %-15s%n",

                    pago.getId(),

                    nombreCliente,

                    pago.getFecha()
                            .format(
                                    FORMATO_FECHA),

                    pago.getImporte(),

                    pago.getLitros(),

                    pago.getCombustible());
        }
    }

    private void registrarEstacion() {

        System.out.println(
                "--- ALTA CONJUNTA DE ESTACIÓN ---");
        System.out.println(
                "La estación se confirma junto con su ficha y al menos un surtidor.");

        String codigo = leerTextoObligatorio("Código de estación: ");
        String nombre = leerTextoObligatorio("Nombre comercial: ");
        String direccion = leerTextoObligatorio("Dirección: ");
        String telefono = leerTextoObligatorio("Teléfono: ");
        LocalDate apertura = leerFecha();

        String codigoFicha = leerTextoObligatorio("Código de ficha: ");
        String serie = leerTextoObligatorio("Serie de tickets: ");
        int siguienteNumero = leerEntero("Siguiente número de ticket: ");
        String textoPie = leerTextoObligatorio("Texto al pie: ");

        int cantidad = leerEntero("Número de surtidores: ");
        List<Surtidor> surtidores = new ArrayList<>();

        for (int i = 1; i <= cantidad; i++) {
            System.out.println("Surtidor " + i + ":");
            String codigoEquipo = leerTextoObligatorio("  Código de equipo: ");
            int numeroVisible = leerEntero("  Número visible: ");
            String combustible = leerTextoObligatorio("  Combustible: ");
            String estado = leerTextoObligatorio(
                    "  Estado (ACTIVO, AVERIADO, FUERA_DE_SERVICIO): ");

            surtidores.add(new Surtidor(
                    codigoEquipo, codigo, numeroVisible, combustible, estado));
        }

        try {
            Estacion estacion = estacionGestor.registrar(
                    codigo,
                    nombre,
                    direccion,
                    telefono,
                    apertura,
                    new FichaFacturacion(
                            codigoFicha,
                            codigo,
                            serie,
                            siguienteNumero,
                            textoPie),
                    surtidores);

            System.out.println(
                    "Estación registrada correctamente: "
                            + estacion.getCodigo());
        } catch (RuntimeException e) {
            System.out.println(
                    "No se pudo registrar la estación: "
                            + e.getMessage());
        }
    }

    private void listarEstaciones() {

        System.out.println("--- ESTACIONES Y SURTIDORES ---");
        List<Estacion> estaciones = estacionGestor.listar();

        if (estaciones.isEmpty()) {
            System.out.println("No hay estaciones registradas.");
            return;
        }

        for (Estacion estacion : estaciones) {
            System.out.println(
                    estacion.getCodigo() + " - "
                            + estacion.getNombreComercial()
                            + " (" + estacion.getFechaApertura() + ")");
            System.out.println("  Dirección: " + estacion.getDireccion());
            System.out.println("  Teléfono: " + estacion.getTelefono());

            for (Surtidor surtidor : estacionGestor
                    .listarSurtidores(estacion.getCodigo())) {
                System.out.println(
                        "  Surtidor " + surtidor.getNumeroVisible()
                                + " [" + surtidor.getCodigoEquipo() + "] "
                                + surtidor.getCombustible() + " - "
                                + surtidor.getEstadoServicio());
            }
        }
    }

    private void cambiarEstadoSurtidor() {

        String codigoEquipo = leerTextoObligatorio("Código de equipo: ");
        String estado = leerTextoObligatorio(
                "Nuevo estado (ACTIVO, AVERIADO, FUERA_DE_SERVICIO): ");

        try {
            estacionGestor.cambiarEstadoSurtidor(codigoEquipo, estado);
            System.out.println("Estado actualizado. El surtidor sigue adscrito a su estación.");
        } catch (RuntimeException e) {
            System.out.println("No se pudo cambiar el estado: " + e.getMessage());
        }
    }

    private void retirarSurtidor() {

        String codigoEquipo = leerTextoObligatorio("Código de equipo: ");

        try {
            estacionGestor.retirarSurtidor(codigoEquipo);
            System.out.println("Surtidor retirado correctamente.");
        } catch (RuntimeException e) {
            System.out.println("No se pudo retirar el surtidor: " + e.getMessage());
        }
    }

    private void registrarEmpleado() {
        System.out.println("--- DAR DE ALTA EMPLEADO ---");
        int numero = leerEntero("Número interno: ");
        String documento = leerTextoObligatorio("Documento: ");
        String nombre = leerTextoObligatorio("Nombre: ");
        String contacto = leerTextoObligatorio("Contacto: ");
        LocalDate incorporacion = leerFecha();
        String estacion = leerTextoObligatorio("Código de estación: ");
        try {
            empleadoGestor.registrar(numero, documento, nombre, contacto,
                    incorporacion, estacion);
            System.out.println("Empleado registrado correctamente.");
        } catch (RuntimeException e) {
            System.out.println("No se pudo registrar el empleado: " + e.getMessage());
        }
    }

    private void listarEmpleados() {
        System.out.println("--- EMPLEADOS ---");
        for (Empleado empleado : empleadoGestor.listar()) {
            System.out.println(empleado.getNumeroInterno() + " - "
                    + empleado.getNombre() + " - "
                    + empleado.getCodigoEstacion() + " - supervisor: "
                    + (empleado.getNumeroSupervisor() == null ? "ninguno" : empleado.getNumeroSupervisor()));
            List<FuncionEmpleado> funciones = empleadoGestor.listarFunciones(empleado.getNumeroInterno());
            for (FuncionEmpleado funcion : funciones) {
                System.out.println("  " + funcion.getId() + " " + funcion.getTipo()
                        + " (" + funcion.getInicio() + " - "
                        + (funcion.getFin() == null ? "actual" : funcion.getFin()) + ")");
            }
        }
    }

    private void asignarSupervisor() {
        int empleado = leerEntero("Número interno del empleado: ");
        System.out.print("Número interno del supervisor (0 para retirar): ");
        String texto = scanner.nextLine().trim();
        try {
            Integer supervisor = Integer.parseInt(texto);
            empleadoGestor.asignarSupervisor(empleado,
                    supervisor == 0 ? null : supervisor);
            System.out.println("Supervisión actualizada.");
        } catch (RuntimeException e) {
            System.out.println("No se pudo actualizar la supervisión: " + e.getMessage());
        }
    }

    private String leerTextoOpcional(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    private String leerTextoObligatorio(
            String mensaje) {

        while (true) {

            System.out.print(mensaje);

            String texto =
                    scanner.nextLine()
                            .trim();

            if (!texto.isEmpty()) {

                return texto;
            }

            System.out.println(
                    "Este campo es obligatorio.");
        }
    }

    private int leerEntero(
            String mensaje) {

        while (true) {

            System.out.print(mensaje);

            String texto =
                    scanner.nextLine()
                            .trim();

            try {

                return Integer.parseInt(texto);

            } catch (NumberFormatException e) {

                System.out.println(
                        "Introduce un número entero válido.");
            }
        }
    }

    private BigDecimal leerDecimalPositivo(
            String mensaje) {

        while (true) {

            System.out.print(mensaje);

            String texto =
                    scanner.nextLine()
                            .trim();

            // Permitimos coma o punto.
            texto =
                    texto.replace(',', '.');

            try {

                BigDecimal valor =
                        new BigDecimal(texto);

                if (valor.compareTo(
                        BigDecimal.ZERO) <= 0) {

                    System.out.println(
                            "Debe ser mayor que cero.");

                    continue;
                }

                if (valor.scale() > 2) {

                    System.out.println(
                            "Puede tener como máximo "
                                    + "dos decimales.");

                    continue;
                }

                return valor;

            } catch (NumberFormatException e) {

                System.out.println(
                        "Introduce una cantidad válida.");
            }
        }
    }

    private LocalDate leerFecha() {

        while (true) {

            System.out.print(
                    "Fecha (dd/MM/aaaa; "
                            + "Enter = hoy): ");

            String texto =
                    scanner.nextLine()
                            .trim();

            if (texto.isEmpty()) {

                return LocalDate.now();
            }

            try {

                return LocalDate.parse(
                        texto,
                        FORMATO_FECHA);

            } catch (DateTimeParseException e) {

                System.out.println(
                        "La fecha no es válida.");
            }
        }
    }
}
