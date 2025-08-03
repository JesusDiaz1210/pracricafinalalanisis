public class Contacto {
    private int id;
    private String nombre;
    private String apellidos;
    private String empresa;
    private String telefono;
    private String correo;

    public Contacto(String nombre, String apellidos, String empresa, String telefono, String correo) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.empresa = empresa;
        this.telefono = telefono;
        this.correo = correo;
    }

    public Contacto(int id, String nombre, String apellidos, String empresa, String telefono, String correo) {
        this(nombre, apellidos, empresa, telefono, correo);
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getEmpresa() {
        return empresa;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Nombre: " + nombre + " " + apellidos + ", Empresa: " + empresa + ", Teléfono: " + telefono + ", Correo: " + correo;
    }
}