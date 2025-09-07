public class Paciente {

    // 1. Atributos privados
    private long id;
    private String nombre;
    private String especie;
    private String raza;
    private int edadMeses;
    private double pesoKg;
    // 2. Sobrecarga de constructores
    /**
     * Constructor completo.
     */
    public Paciente(long id, String nombre, String especie, String raza, int edadMeses, double pesoKg) {
        this.setId(id);
        this.setNombre(nombre);
        this.setEspecie(especie);
        this.setRaza(raza);
        this.setEdadMeses(edadMeses);
        this.setPesoKg(pesoKg);
    }
    /**
     * Constructor sobrecargado con valores por defecto.
     */
    public Paciente(long id, String nombre, String especie) {
        this(id, nombre, especie, "mestizo", 1, 1.0);
    }

    // Getters y Setters con validaciones

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = (id > 0) ? id : 0;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = (nombre != null && !nombre.trim().isEmpty()) ? nombre : "Sin nombre";
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public int getEdadMeses() {
        return edadMeses;
    }

    public void setEdadMeses(int edadMeses) {
        // Validación: la edad no puede ser negativa.
        this.edadMeses = (edadMeses > 0) ? edadMeses : 1;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = (pesoKg > 0) ? pesoKg : 1.0;
    }

    /**
     * Método helper para determinar si es un cachorro (perro de menos de 12 meses).
     * Requerido para la Parte C.
     */
    public boolean esCachorro() {
        return "perro".equalsIgnoreCase(this.especie) && this.edadMeses < 12;
    }

    /**
     * Método para obtener un resumen del paciente.
     */
    public String resumen() {
        return String.format("ID: %d, Nombre: %s, Especie: %s, Edad: %d meses, Peso: %.1f kg", id, nombre, especie, edadMeses, pesoKg);
 }
}
