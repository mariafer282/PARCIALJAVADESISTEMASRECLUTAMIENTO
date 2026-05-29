package modelo;

public class GradoEstudio {
    private String descripcion; // [cite: 70]

    public GradoEstudio(String descripcion) {
        this.descripcion = descripcion;
    }

    // Getters y Setters
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}