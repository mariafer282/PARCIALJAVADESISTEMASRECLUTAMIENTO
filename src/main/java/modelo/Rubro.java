package modelo;

public class Rubro {
    private String nombre; // [cite: 36]
    private boolean estado; // [cite: 36]

    public Rubro(String nombre) {
        this.nombre = nombre;
        this.estado = true; // Por defecto activo al registrarse
    }

    public boolean habilitar() { // [cite: 37]
        this.estado = true;
        return true;
    }

    public boolean deshabilitar() { // [cite: 38]
        this.estado = false;
        return true;
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public boolean isEstado() { return estado; }
    public void setEstado(boolean estado) { this.estado = estado; }
}