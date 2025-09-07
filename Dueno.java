public class Dueno {

    // 1.Atributos privados para proteger los datos.
    private long id;
    private String nombreCompleto;
    private String telefono;
    private String email;
    private String direccion;
    // 2. Sobrecarga de constructores
    /**
     * Constructor completo.
     * Se usan los setters aquí para reutilizar las validaciones.
     */
    public Dueno(long id, String nombreCompleto, String telefono, String email, String direccion) {
        this.setId(id);
        this.setNombreCompleto(nombreCompleto);
        this.setTelefono(telefono);
        this.setEmail(email);
        this.setDireccion(direccion);
    }
    /**
     * Constructor sobrecargado con valores por defecto.
     * Llama al constructor principal usando this(...) para no repetir código.
     */
    public Dueno(long id, String nombreCompleto, String telefono) {
        this(id, nombreCompleto, telefono, null, "sin dirección");
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = (id > 0) ? id : 0;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = (nombreCompleto != null && !nombreCompleto.trim().isEmpty()) ? nombreCompleto : "Nombre no válido";
    }
    public String getTelefono() {
        return telefono;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    /**
     * Método para obtener un resumen de la información del dueño.
     *
     */
    public String resumen() {
        return String.format("ID: %d, Nombre: %s, Teléfono: %s", id, nombreCompleto, telefono);
}
}