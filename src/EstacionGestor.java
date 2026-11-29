import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EstacionGestor {

    private final Almacenamiento almacenamiento;
    private List<Estacion> estaciones;
    private List<FichaFacturacion> fichas;
    private List<Surtidor> surtidores;

    public EstacionGestor(Almacenamiento almacenamiento) {
        this.almacenamiento = almacenamiento;

        try {
            EstacionesDatos datos = almacenamiento.cargarEstaciones();
            this.estaciones = datos.getEstaciones();
            this.fichas = datos.getFichas();
            this.surtidores = datos.getSurtidores();
        } catch (IOException e) {
            throw new RuntimeException(
                    "No se pudieron cargar las estaciones.", e);
        }
    }

    public Estacion registrar(String codigo, String nombreComercial,
                              String direccion, String telefono,
                              LocalDate fechaApertura,
                              FichaFacturacion ficha,
                              List<Surtidor> nuevosSurtidores) {

        codigo = obligatorio(codigo, "El código de estación es obligatorio.");
        nombreComercial = obligatorio(nombreComercial,
                "El nombre comercial es obligatorio.");
        direccion = obligatorio(direccion, "La dirección es obligatoria.");
        telefono = obligatorio(telefono, "El teléfono es obligatorio.");

        if (fechaApertura == null) {
            throw new IllegalArgumentException(
                    "La fecha de apertura es obligatoria.");
        }

        if (buscarPorCodigo(codigo) != null) {
            throw new IllegalArgumentException(
                    "El código de estación ya está registrado.");
        }

        validarFicha(ficha, codigo);

        if (nuevosSurtidores == null || nuevosSurtidores.isEmpty()) {
            throw new IllegalArgumentException(
                    "La estación debe tener al menos un surtidor.");
        }

        validarSurtidores(codigo, nuevosSurtidores);

        Estacion nuevaEstacion = new Estacion(
                codigo, nombreComercial, direccion, telefono, fechaApertura);

        List<Estacion> nuevasEstaciones = new ArrayList<>(estaciones);
        List<FichaFacturacion> nuevasFichas = new ArrayList<>(fichas);
        List<Surtidor> nuevosSurtidoresTotales = new ArrayList<>(surtidores);

        nuevasEstaciones.add(nuevaEstacion);
        nuevasFichas.add(ficha);
        nuevosSurtidoresTotales.addAll(nuevosSurtidores);

        guardar(new EstacionesDatos(
                nuevasEstaciones, nuevasFichas, nuevosSurtidoresTotales));

        estaciones = nuevasEstaciones;
        fichas = nuevasFichas;
        surtidores = nuevosSurtidoresTotales;

        return nuevaEstacion;
    }

    public List<Estacion> listar() {
        return new ArrayList<>(estaciones);
    }

    public Estacion buscarPorCodigo(String codigo) {
        for (Estacion estacion : estaciones) {
            if (estacion.getCodigo().equals(codigo)) {
                return estacion;
            }
        }
        return null;
    }

    public List<FichaFacturacion> listarFichas() {
        return new ArrayList<>(fichas);
    }

    public List<Surtidor> listarSurtidores(String codigoEstacion) {
        List<Surtidor> resultado = new ArrayList<>();

        for (Surtidor surtidor : surtidores) {
            if (surtidor.getCodigoEstacion().equals(codigoEstacion)) {
                resultado.add(surtidor);
            }
        }

        return resultado;
    }

    public void cambiarEstadoSurtidor(String codigoEquipo,
                                      String nuevoEstado) {
        nuevoEstado = validarEstado(nuevoEstado);
        List<Surtidor> nuevaLista = new ArrayList<>();
        boolean encontrado = false;

        for (Surtidor surtidor : surtidores) {
            if (surtidor.getCodigoEquipo().equals(codigoEquipo)) {
                nuevaLista.add(new Surtidor(
                        surtidor.getCodigoEquipo(),
                        surtidor.getCodigoEstacion(),
                        surtidor.getNumeroVisible(),
                        surtidor.getCombustible(),
                        nuevoEstado));
                encontrado = true;
            } else {
                nuevaLista.add(surtidor);
            }
        }

        if (!encontrado) {
            throw new IllegalArgumentException(
                    "No existe un surtidor con ese código.");
        }

        guardar(new EstacionesDatos(estaciones, fichas, nuevaLista));
        surtidores = nuevaLista;
    }

    public void retirarSurtidor(String codigoEquipo) {
        Surtidor encontrado = null;

        for (Surtidor surtidor : surtidores) {
            if (surtidor.getCodigoEquipo().equals(codigoEquipo)) {
                encontrado = surtidor;
                break;
            }
        }

        if (encontrado == null) {
            throw new IllegalArgumentException(
                    "No existe un surtidor con ese código.");
        }

        if (listarSurtidores(encontrado.getCodigoEstacion()).size() <= 1) {
            throw new IllegalArgumentException(
                    "No se puede retirar el último surtidor de una estación.");
        }

        List<Surtidor> nuevaLista = new ArrayList<>();
        for (Surtidor surtidor : surtidores) {
            if (!surtidor.getCodigoEquipo().equals(codigoEquipo)) {
                nuevaLista.add(surtidor);
            }
        }

        guardar(new EstacionesDatos(estaciones, fichas, nuevaLista));
        surtidores = nuevaLista;
    }

    private void validarFicha(FichaFacturacion ficha,
                              String codigoEstacion) {
        if (ficha == null) {
            throw new IllegalArgumentException(
                    "La ficha de facturación es obligatoria.");
        }

        if (!codigoEstacion.equals(ficha.getCodigoEstacion())) {
            throw new IllegalArgumentException(
                    "La ficha debe pertenecer a la estación.");
        }

        obligatorio(ficha.getCodigo(),
                "El código de ficha es obligatorio.");
        obligatorio(ficha.getSerieTickets(),
                "La serie de tickets es obligatoria.");
        obligatorio(ficha.getTextoPie(),
                "El texto al pie es obligatorio.");

        if (ficha.getSiguienteNumero() <= 0) {
            throw new IllegalArgumentException(
                    "El siguiente número debe ser positivo.");
        }

        for (FichaFacturacion existente : fichas) {
            if (existente.getCodigo().equals(ficha.getCodigo())
                    || existente.getCodigoEstacion()
                    .equals(codigoEstacion)) {
                throw new IllegalArgumentException(
                        "La ficha o la estación ya tienen una ficha.");
            }
        }
    }

    private void validarSurtidores(String codigoEstacion,
                                   List<Surtidor> nuevos) {
        List<Integer> numeros = new ArrayList<>();
        List<String> codigosEquipos = new ArrayList<>();

        for (Surtidor surtidor : nuevos) {
            if (surtidor == null) {
                throw new IllegalArgumentException(
                        "No se puede registrar un surtidor vacío.");
            }

            if (!codigoEstacion.equals(surtidor.getCodigoEstacion())) {
                throw new IllegalArgumentException(
                        "El surtidor debe pertenecer a la estación.");
            }

            obligatorio(surtidor.getCodigoEquipo(),
                    "El código de equipo es obligatorio.");
            obligatorio(surtidor.getCombustible(),
                    "El combustible es obligatorio.");
            validarEstado(surtidor.getEstadoServicio());

            if (surtidor.getNumeroVisible() <= 0) {
                throw new IllegalArgumentException(
                        "El número visible debe ser positivo.");
            }

            if (numeros.contains(surtidor.getNumeroVisible())) {
                throw new IllegalArgumentException(
                        "El número visible no puede repetirse en la estación.");
            }
            numeros.add(surtidor.getNumeroVisible());

            if (codigosEquipos.contains(surtidor.getCodigoEquipo())) {
                throw new IllegalArgumentException(
                        "El código de equipo no puede repetirse.");
            }
            codigosEquipos.add(surtidor.getCodigoEquipo());

            for (Surtidor existente : surtidores) {
                if (existente.getCodigoEquipo()
                        .equals(surtidor.getCodigoEquipo())) {
                    throw new IllegalArgumentException(
                            "El código de equipo ya está registrado.");
                }
            }
        }
    }

    private String obligatorio(String texto, String mensaje) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException(mensaje);
        }
        return texto.trim();
    }

    private String validarEstado(String estado) {
        estado = obligatorio(estado, "El estado de servicio es obligatorio.")
                .toUpperCase();

        if (!estado.equals("ACTIVO")
                && !estado.equals("AVERIADO")
                && !estado.equals("FUERA_DE_SERVICIO")) {
            throw new IllegalArgumentException(
                    "Estado no válido. Usa ACTIVO, AVERIADO o FUERA_DE_SERVICIO.");
        }

        return estado;
    }

    private void guardar(EstacionesDatos datos) {
        try {
            almacenamiento.guardarEstaciones(datos);
        } catch (IOException e) {
            throw new RuntimeException(
                    "No se pudieron guardar las estaciones.", e);
        }
    }
}
