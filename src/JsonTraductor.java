import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class JsonTraductor {

    public static String empleadosAJson(EmpleadosDatos datos) {
        StringBuilder json = new StringBuilder("{\n  \"empleados\":[");
        List<Empleado> empleados = datos.getEmpleados();
        for (int i = 0; i < empleados.size(); i++) {
            if (i > 0) json.append(",");
            Empleado e = empleados.get(i);
            json.append("{\"numeroInterno\":").append(e.getNumeroInterno())
                    .append(",\"documento\":\"").append(escapar(e.getDocumentoIdentidad()))
                    .append("\",\"nombre\":\"").append(escapar(e.getNombre()))
                    .append("\",\"contacto\":\"").append(escapar(e.getContacto()))
                    .append("\",\"fechaIncorporacion\":\"").append(e.getFechaIncorporacion())
                    .append("\",\"estacionCodigo\":\"").append(escapar(e.getCodigoEstacion()))
                    .append("\",\"supervisor\":").append(e.getNumeroSupervisor() == null ? "0" : e.getNumeroSupervisor())
                    .append("}");
        }
        json.append("],\n  \"funciones\":[");
        List<FuncionEmpleado> funciones = datos.getFunciones();
        for (int i = 0; i < funciones.size(); i++) {
            if (i > 0) json.append(",");
            FuncionEmpleado f = funciones.get(i);
            json.append("{\"id\":").append(f.getId())
                    .append(",\"empleadoNumero\":").append(f.getNumeroEmpleado())
                    .append(",\"tipo\":\"").append(f.getTipo()).append("\"")
                    .append(",\"inicio\":\"").append(f.getInicio()).append("\"")
                    .append(",\"fin\":\"").append(f.getFin() == null ? "" : f.getFin()).append("\"")
                    .append(",\"limite\":\"").append(decimal(f.getLimiteDevolucion())).append("\"")
                    .append(",\"acreditacion\":\"").append(escapar(f.getNumeroAcreditacion())).append("\"")
                    .append(",\"caducidad\":\"").append(f.getCaducidadAcreditacion() == null ? "" : f.getCaducidadAcreditacion()).append("\"")
                    .append(",\"presupuesto\":\"").append(decimal(f.getPresupuestoCompras())).append("\"")
                    .append(",\"nivel\":").append(f.getNivelAutorizacion() == null ? 0 : f.getNivelAutorizacion())
                    .append("}");
        }
        return json.append("]\n}").toString();
    }

    private static String decimal(BigDecimal valor) {
        return valor == null ? "" : valor.toPlainString();
    }

    /*
     * Convierte todos los clientes en un único documento JSON.
     * El map convierte cada Cliente en su representación JSON.
     * El reduce une esas representaciones utilizando comas.
     */
    public static String clientesAJson(List<Cliente> clientes) {

        String contenido = clientes.stream()
                .map(cliente -> clienteAJson(cliente))
                .reduce("", (acumulado, actual) -> {

                    if (acumulado.isEmpty()) {
                        return actual;
                    }

                    return acumulado + "," + actual;
                });

        return "{\n" +
                "  \"clientes\": [" +
                contenido +
                "]\n" +
                "}";
    }

    /*
     * Convierte un cliente individual en JSON.
     */
    private static String clienteAJson(Cliente cliente) {

        return "{"
                + "\"id\":" + cliente.getId() + ","
                + "\"codigo\":\"" + escapar(cliente.getCodigo()) + "\","
                + "\"nombre\":\"" + escapar(cliente.getNombre()) + "\","
                + "\"telefono\":\"" + escapar(cliente.getTelefono()) + "\","
                + "\"correo\":\"" + escapar(cliente.getCorreo()) + "\","
                + "\"matricula\":\"" + escapar(cliente.getMatricula()) + "\""
                + "}";
    }

    public static String tarjetasAJson(List<TarjetaFidelizacion> tarjetas) {
        StringBuilder json = new StringBuilder("{\n  \"tarjetas\":[");
        for (int i = 0; i < tarjetas.size(); i++) {
            if (i > 0) {
                json.append(",");
            }
            TarjetaFidelizacion tarjeta = tarjetas.get(i);
            json.append("{\"numero\":\"").append(escapar(tarjeta.getNumero()))
                    .append("\",\"fechaEmision\":\"").append(tarjeta.getFechaEmision())
                    .append("\",\"fechaAsignacion\":");
            if (tarjeta.getFechaAsignacion() == null) {
                json.append("null");
            } else {
                json.append("\"").append(tarjeta.getFechaAsignacion()).append("\"");
            }
            json.append(",\"clienteId\":");
            if (tarjeta.getIdCliente() == null) {
                json.append("null");
            } else {
                json.append(tarjeta.getIdCliente());
            }
            json.append("}");
        }
        return json.append("]\n}").toString();
    }

    /*
     * Convierte todos los pagos en JSON.
     */
    public static String pagosAJson(List<Pago> pagos) {

        String contenido = pagos.stream()
                .map(pago -> pagoAJson(pago))
                .reduce("", (acumulado, actual) -> {

                    if (acumulado.isEmpty()) {
                        return actual;
                    }

                    return acumulado + "," + actual;
                });

        return "{\n" +
                "  \"pagos\": [" +
                contenido +
                "]\n" +
                "}";
    }

    public static String estacionesAJson(EstacionesDatos datos) {

        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("  \"estaciones\": [");

        for (int i = 0; i < datos.getEstaciones().size(); i++) {
            if (i > 0) {
                json.append(",");
            }
            json.append(estacionAJson(datos.getEstaciones().get(i)));
        }

        json.append("],\n  \"fichas\": [");

        for (int i = 0; i < datos.getFichas().size(); i++) {
            if (i > 0) {
                json.append(",");
            }
            json.append(fichaAJson(datos.getFichas().get(i)));
        }

        json.append("],\n  \"surtidores\": [");

        for (int i = 0; i < datos.getSurtidores().size(); i++) {
            if (i > 0) {
                json.append(",");
            }
            json.append(surtidorAJson(datos.getSurtidores().get(i)));
        }

        json.append("]\n}");
        return json.toString();
    }

    private static String estacionAJson(Estacion estacion) {
        return "{"
                + "\"codigo\":\"" + escapar(estacion.getCodigo()) + "\","
                + "\"nombreComercial\":\"" + escapar(estacion.getNombreComercial()) + "\","
                + "\"direccion\":\"" + escapar(estacion.getDireccion()) + "\","
                + "\"telefono\":\"" + escapar(estacion.getTelefono()) + "\","
                + "\"fechaApertura\":\"" + estacion.getFechaApertura() + "\""
                + "}";
    }

    private static String fichaAJson(FichaFacturacion ficha) {
        return "{"
                + "\"codigo\":\"" + escapar(ficha.getCodigo()) + "\","
                + "\"estacionCodigo\":\"" + escapar(ficha.getCodigoEstacion()) + "\","
                + "\"serieTickets\":\"" + escapar(ficha.getSerieTickets()) + "\","
                + "\"siguienteNumero\":" + ficha.getSiguienteNumero() + ","
                + "\"textoPie\":\"" + escapar(ficha.getTextoPie()) + "\""
                + "}";
    }

    private static String surtidorAJson(Surtidor surtidor) {
        return "{"
                + "\"codigoEquipo\":\"" + escapar(surtidor.getCodigoEquipo()) + "\","
                + "\"estacionCodigo\":\"" + escapar(surtidor.getCodigoEstacion()) + "\","
                + "\"numeroVisible\":" + surtidor.getNumeroVisible() + ","
                + "\"combustible\":\"" + escapar(surtidor.getCombustible()) + "\","
                + "\"estadoServicio\":\"" + escapar(surtidor.getEstadoServicio()) + "\""
                + "}";
    }

    /*
     * Convierte un pago individual en JSON.
     */
    private static String pagoAJson(Pago pago) {

        return "{"
                + "\"id\":" + pago.getId() + ","
                + "\"clienteId\":" + (pago.getIdCliente() == null ? "null" : pago.getIdCliente()) + ","
                + "\"fecha\":\"" + pago.getFecha() + "\","
                + "\"importe\":" + pago.getImporte().toPlainString() + ","
                + "\"litros\":" + pago.getLitros().toPlainString() + ","
                + "\"combustible\":\"" + escapar(pago.getCombustible()) + "\""
                + "}";
    }

    /*
     * Escapa los caracteres que tienen un significado especial
     * dentro de una cadena JSON.
     */
    private static String escapar(String texto) {

        return texto
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r");
    }

    /*
     * Convierte el JSON de clientes en objetos Cliente.
     */
    public static List<Cliente> jsonAClientes(String json) throws java.io.IOException {

        validarInicio(json, "clientes");

        String contenido = obtenerArray(json, "clientes");

        List<String> objetos = separarObjetos(contenido);

        List<Cliente> clientes = new ArrayList<>();

        for (String objeto : objetos) {

            int id = Integer.parseInt(obtenerValor(objeto, "id"));
            String codigo = obtenerTextoOpcional(objeto, "codigo", "CLI" + String.format("%04d", id));
            String nombre = obtenerTexto(objeto, "nombre");
            String telefono = obtenerTexto(objeto, "telefono");
            String correo = obtenerTextoOpcional(objeto, "correo", "");
            String matricula = obtenerTexto(objeto, "matricula");

            clientes.add(
                    new Cliente(id, codigo, nombre, telefono, correo, matricula)
            );
        }

        return clientes;
    }

    /*
     * Convierte el JSON de pagos en objetos Pago.
     */
    public static List<Pago> jsonAPagos(String json) throws java.io.IOException {

        validarInicio(json, "pagos");

        String contenido = obtenerArray(json, "pagos");

        List<String> objetos = separarObjetos(contenido);

        List<Pago> pagos = new ArrayList<>();

        for (String objeto : objetos) {

            int id = Integer.parseInt(
                    obtenerValor(objeto, "id")
            );

            String clienteIdTexto = obtenerValor(objeto, "clienteId");
            Integer idCliente = clienteIdTexto.equals("null") || clienteIdTexto.isEmpty()
                    ? null : Integer.parseInt(clienteIdTexto);

            LocalDate fecha = LocalDate.parse(
                    obtenerTexto(objeto, "fecha")
            );

            BigDecimal importe = new BigDecimal(
                    obtenerValor(objeto, "importe")
            );

            BigDecimal litros = new BigDecimal(
                    obtenerValor(objeto, "litros")
            );

            String combustible = obtenerTexto(
                    objeto,
                    "combustible"
            );

            pagos.add(
                    new Pago(
                            id,
                            idCliente,
                            fecha,
                            importe,
                            litros,
                            combustible
                    )
            );
        }

        return pagos;
    }

    public static List<TarjetaFidelizacion> jsonATarjetas(String json)
            throws java.io.IOException {
        validarInicio(json, "tarjetas");
        List<TarjetaFidelizacion> tarjetas = new ArrayList<>();
        for (String objeto : separarObjetos(obtenerArray(json, "tarjetas"))) {
            String numero = obtenerTexto(objeto, "numero");
            LocalDate fechaEmision = LocalDate.parse(obtenerTexto(objeto, "fechaEmision"));
            LocalDate fechaAsignacion = objeto.contains("\"fechaAsignacion\":null")
                    ? null : LocalDate.parse(obtenerTexto(objeto, "fechaAsignacion"));
            String clienteIdTexto = obtenerValor(objeto, "clienteId");
            Integer idCliente = clienteIdTexto.equals("null")
                    ? null : Integer.parseInt(clienteIdTexto);
            tarjetas.add(new TarjetaFidelizacion(numero, fechaEmision,
                    fechaAsignacion, idCliente));
        }
        return tarjetas;
    }

    public static EstacionesDatos jsonAEstaciones(String json)
            throws java.io.IOException {

        validarInicio(json, "estaciones");

        List<Estacion> estaciones = new ArrayList<>();
        String estacionesJson = obtenerArray(json, "estaciones");

        for (String objeto : separarObjetos(estacionesJson)) {
            estaciones.add(new Estacion(
                    obtenerTexto(objeto, "codigo"),
                    obtenerTexto(objeto, "nombreComercial"),
                    obtenerTexto(objeto, "direccion"),
                    obtenerTexto(objeto, "telefono"),
                    LocalDate.parse(obtenerTexto(objeto, "fechaApertura"))));
        }

        List<FichaFacturacion> fichas = new ArrayList<>();
        String fichasJson = obtenerArray(json, "fichas");

        for (String objeto : separarObjetos(fichasJson)) {
            fichas.add(new FichaFacturacion(
                    obtenerTexto(objeto, "codigo"),
                    obtenerTexto(objeto, "estacionCodigo"),
                    obtenerTexto(objeto, "serieTickets"),
                    Integer.parseInt(obtenerValor(objeto, "siguienteNumero")),
                    obtenerTexto(objeto, "textoPie")));
        }

        List<Surtidor> surtidores = new ArrayList<>();
        String surtidoresJson = obtenerArray(json, "surtidores");

        for (String objeto : separarObjetos(surtidoresJson)) {
            surtidores.add(new Surtidor(
                    obtenerTexto(objeto, "codigoEquipo"),
                    obtenerTexto(objeto, "estacionCodigo"),
                    Integer.parseInt(obtenerValor(objeto, "numeroVisible")),
                    obtenerTexto(objeto, "combustible"),
                    obtenerTexto(objeto, "estadoServicio")));
        }

        return new EstacionesDatos(estaciones, fichas, surtidores);
    }

    public static EmpleadosDatos jsonAEmpleados(String json)
            throws java.io.IOException {
        validarInicio(json, "empleados");
        List<Empleado> empleados = new ArrayList<>();
        for (String objeto : separarObjetos(obtenerArray(json, "empleados"))) {
            int supervisor = Integer.parseInt(obtenerValor(objeto, "supervisor"));
            empleados.add(new Empleado(
                    Integer.parseInt(obtenerValor(objeto, "numeroInterno")),
                    obtenerTexto(objeto, "documento"), obtenerTexto(objeto, "nombre"),
                    obtenerTexto(objeto, "contacto"),
                    LocalDate.parse(obtenerTexto(objeto, "fechaIncorporacion")),
                    obtenerTexto(objeto, "estacionCodigo"), supervisor == 0 ? null : supervisor));
        }
        List<FuncionEmpleado> funciones = new ArrayList<>();
        for (String objeto : separarObjetos(obtenerArray(json, "funciones"))) {
            String fin = obtenerTexto(objeto, "fin");
            String caducidad = obtenerTexto(objeto, "caducidad");
            String limite = obtenerTexto(objeto, "limite");
            String presupuesto = obtenerTexto(objeto, "presupuesto");
            int nivel = Integer.parseInt(obtenerValor(objeto, "nivel"));
            funciones.add(new FuncionEmpleado(
                    Integer.parseInt(obtenerValor(objeto, "id")),
                    Integer.parseInt(obtenerValor(objeto, "empleadoNumero")),
                    TipoFuncion.valueOf(obtenerTexto(objeto, "tipo")),
                    LocalDate.parse(obtenerTexto(objeto, "inicio")),
                    fin.isEmpty() ? null : LocalDate.parse(fin),
                    limite.isEmpty() ? null : new BigDecimal(limite),
                    obtenerTexto(objeto, "acreditacion"),
                    caducidad.isEmpty() ? null : LocalDate.parse(caducidad),
                    presupuesto.isEmpty() ? null : new BigDecimal(presupuesto),
                    nivel == 0 ? null : nivel));
        }
        return new EmpleadosDatos(empleados, funciones);
    }

    private static void validarInicio(
            String json,
            String nombreArray) throws java.io.IOException {

        if (json == null || json.trim().isEmpty()) {
            throw new java.io.IOException(
                    "El JSON está vacío."
            );
        }

        String limpio = json.trim();

        if (!limpio.startsWith("{") ||
                !limpio.endsWith("}")) {

            throw new java.io.IOException(
                    "El JSON no tiene una estructura válida."
            );
        }

        if (!limpio.contains("\"" + nombreArray + "\"")) {

            throw new java.io.IOException(
                    "No se encuentra el apartado " + nombreArray + "."
            );
        }
    }

    /*
     * Extrae el contenido del array:
     * "clientes": [ ... ]
     */
    private static String obtenerArray(
            String json,
            String nombre) throws java.io.IOException {

        String buscado = "\"" + nombre + "\"";

        int posicionNombre = json.indexOf(buscado);

        if (posicionNombre == -1) {
            throw new java.io.IOException(
                    "No se encuentra " + nombre + "."
            );
        }

        int inicio = json.indexOf(
                "[",
                posicionNombre
        );

        if (inicio == -1) {
            throw new java.io.IOException(
                    "No se encuentra el array de " + nombre + "."
            );
        }

        int fin = encontrarCierreArray(json, inicio);

        if (fin == -1) {
            throw new java.io.IOException(
                    "El array de " + nombre + " no está cerrado."
            );
        }

        return json.substring(
                inicio + 1,
                fin
        ).trim();
    }

    /*
     * Busca el ] correspondiente al [.
     * Tiene en cuenta si estamos dentro de una cadena.
     */
    private static int encontrarCierreArray(
            String texto,
            int inicio) {

        int nivel = 0;
        boolean dentroCadena = false;
        boolean escapado = false;

        for (int i = inicio; i < texto.length(); i++) {

            char caracter = texto.charAt(i);

            if (escapado) {
                escapado = false;
                continue;
            }

            if (caracter == '\\' && dentroCadena) {
                escapado = true;
                continue;
            }

            if (caracter == '"') {
                dentroCadena = !dentroCadena;
                continue;
            }

            if (!dentroCadena) {

                if (caracter == '[') {
                    nivel++;
                }

                if (caracter == ']') {
                    nivel--;

                    if (nivel == 0) {
                        return i;
                    }
                }
            }
        }

        return -1;
    }

    /*
     * Separa:
     *
     * {"id":1,...},{"id":2,...}
     *
     * en objetos individuales.
     */
    private static List<String> separarObjetos(
            String contenido) throws java.io.IOException {

        List<String> objetos = new ArrayList<>();

        if (contenido.isEmpty()) {
            return objetos;
        }

        int inicioObjeto = -1;
        int nivel = 0;
        boolean dentroCadena = false;
        boolean escapado = false;

        for (int i = 0; i < contenido.length(); i++) {

            char caracter = contenido.charAt(i);

            if (escapado) {
                escapado = false;
                continue;
            }

            if (caracter == '\\' && dentroCadena) {
                escapado = true;
                continue;
            }

            if (caracter == '"') {
                dentroCadena = !dentroCadena;
                continue;
            }

            if (dentroCadena) {
                continue;
            }

            if (caracter == '{') {

                if (nivel == 0) {
                    inicioObjeto = i;
                }

                nivel++;
            }

            if (caracter == '}') {

                nivel--;

                if (nivel == 0 && inicioObjeto != -1) {

                    objetos.add(
                            contenido.substring(
                                    inicioObjeto,
                                    i + 1
                            )
                    );

                    inicioObjeto = -1;
                }
            }
        }

        if (nivel != 0) {
            throw new java.io.IOException(
                    "Existe un objeto JSON mal cerrado."
            );
        }

        return objetos;
    }

    /*
     * Obtiene un valor que no está entre comillas.
     *
     * Ejemplo:
     * "id": 1
     */
    private static String obtenerValor(
            String objeto,
            String nombre) throws java.io.IOException {

        String buscado = "\"" + nombre + "\"";

        int posicion = objeto.indexOf(buscado);

        if (posicion == -1) {
            throw new java.io.IOException(
                    "Falta el campo " + nombre + "."
            );
        }

        int dosPuntos = objeto.indexOf(
                ":",
                posicion
        );

        if (dosPuntos == -1) {
            throw new java.io.IOException(
                    "El campo " + nombre + " no tiene valor."
            );
        }

        int inicio = dosPuntos + 1;

        int coma = objeto.indexOf(",", inicio);

        int fin;

        if (coma == -1) {
            fin = objeto.length() - 1;
        } else {
            fin = coma;
        }

        String valor = objeto.substring(
                inicio,
                fin
        ).trim();

        if (valor.startsWith("\"")) {
            throw new java.io.IOException(
                    "El campo " + nombre +
                            " debería ser numérico."
            );
        }

        return valor;
    }

    /*
     * Obtiene un valor de texto:
     *
     * "nombre":"Ana López"
     */
    private static String obtenerTexto(
            String objeto,
            String nombre) throws java.io.IOException {

        String buscado = "\"" + nombre + "\"";

        int posicion = objeto.indexOf(buscado);

        if (posicion == -1) {
            throw new java.io.IOException(
                    "Falta el campo " + nombre + "."
            );
        }

        int dosPuntos = objeto.indexOf(
                ":",
                posicion
        );

        if (dosPuntos == -1) {
            throw new java.io.IOException(
                    "El campo " + nombre + " no tiene valor."
            );
        }

        int inicio = dosPuntos + 1;

        while (inicio < objeto.length()
                && Character.isWhitespace(
                objeto.charAt(inicio))) {

            inicio++;
        }

        if (inicio >= objeto.length()
                || objeto.charAt(inicio) != '"') {

            throw new java.io.IOException(
                    "El campo " + nombre +
                            " debería ser texto."
            );
        }

        StringBuilder resultado = new StringBuilder();

        boolean escapado = false;

        for (int i = inicio + 1;
             i < objeto.length();
             i++) {

            char caracter = objeto.charAt(i);

            if (escapado) {

                if (caracter == 'n') {
                    resultado.append('\n');
                } else if (caracter == 'r') {
                    resultado.append('\r');
                } else if (caracter == '"') {
                    resultado.append('"');
                } else if (caracter == '\\') {
                    resultado.append('\\');
                } else {
                    throw new java.io.IOException(
                            "Escape JSON no válido."
                    );
                }

                escapado = false;

            } else if (caracter == '\\') {

                escapado = true;

            } else if (caracter == '"') {

                return resultado.toString();

            } else {

                resultado.append(caracter);
            }
        }

        throw new java.io.IOException(
                "Texto JSON sin cerrar."
        );
    }

    private static String obtenerTextoOpcional(String objeto, String nombre,
                                               String valorPorDefecto)
            throws java.io.IOException {
        if (!objeto.contains("\"" + nombre + "\"")) {
            return valorPorDefecto;
        }
        return obtenerTexto(objeto, nombre);
    }
}
