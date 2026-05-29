package modelo;

public class Requisito {
    private int orden; // [cite: 57]
    private String descripcion; // [cite: 58]
    private boolean estado; // [cite: 58]

    public Requisito(int orden, String descripcion) {
        this.orden = orden;
        this.descripcion = descripcion;
        this.estado = true;
    }

    public boolean habilitar() { // [cite: 59]
        this.estado = true;
        return true;
    }

    public boolean deshabilitar() { // [cite: 60]
        this.estado = false;
        return true;
    }

    // Getters y Setters
    public int getOrden() { return orden; }
    public void setOrden(int orden) { this.orden = orden; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public boolean isEstado() { return estado; }
    public void setEstado(boolean estado) { this.estado = estado; }
}