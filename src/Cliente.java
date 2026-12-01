public class Cliente {
    private final int id;
    private final String codigo;
    private final String nombre;
    private final String telefono;
    private final String correo;
    private final String matricula;

    public Cliente(int id, String nombre, String telefono, String matricula) {
        this(id, "CLI" + String.format("%04d", id), nombre, telefono, "", matricula);
    }

    public Cliente(int id, String codigo, String nombre, String telefono,
                   String correo, String matricula) {
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
        this.matricula = matricula;
    }

    public int getId() {
        return id;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public String getMatricula() {
        return matricula;
    }

}
