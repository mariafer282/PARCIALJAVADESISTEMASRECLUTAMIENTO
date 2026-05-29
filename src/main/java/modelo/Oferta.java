package modelo;

import java.util.Date;

public class Oferta {
    private String puesto; // [cite: 62]
    private String descripcion; // [cite: 63]
    private String area; // [cite: 63]
    private Date fechaInicio; // [cite: 64]
    private Date fechaTermino; // [cite: 65]
    
    // Asociación requerida: Arreglo de Requisitos [cite: 7, 67]
    private Requisito[] requisitos;
    private int contadorRequisitos;

    public Oferta(String puesto, String descripcion, String area, Date fechaInicio, Date fechaTermino) {
        this.puesto = puesto;
        this.descripcion = descripcion;
        this.area = area;
        this.fechaInicio = fechaInicio;
        this.fechaTermino = fechaTermino;
        this.requisitos = new Requisito[30]; // Capacidad máxima prudente para el examen
        this.contadorRequisitos = 0;
    }

    public boolean agregarRequisito(int orden, String descripcion) { // [cite: 66]
        if (contadorRequisitos < requisitos.length) {
            requisitos[contadorRequisitos] = new Requisito(orden, descripcion);
            contadorRequisitos++;
            return true;
        }
        return false;
    }

    public boolean eliminarRequisito(int orden) { // [cite: 68]
        for (int i = 0; i < contadorRequisitos; i++) {
            if (requisitos[i].getOrden() == orden) {
                // Desplazar los elementos para no dejar vacíos en el arreglo
                for (int j = i; j < contadorRequisitos - 1; j++) {
                    requisitos[j] = requisitos[j + 1];
                }
                requisitos[contadorRequisitos - 1] = null;
                contadorRequisitos--;
                return true;
            }
        }
        return false;
    }

    public Requisito[] getRequisitos() { // [cite: 67]
        // Retorna un arreglo exactamente con los elementos registrados actualizados
        Requisito[] copiaActivos = new Requisito[contadorRequisitos];
        System.arraycopy(requisitos, 0, copiaActivos, 0, contadorRequisitos);
        return copiaActivos;
    }

    // Getters y Setters estándar
    public String getPuesto() { return puesto; }
    public void setPuesto(String puesto) { this.puesto = puesto; }
    public String getDescripcion() { return descripcion; }
    public void setOriginalDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getArea() { return area; }
    public void setArea(String area) { this.area = area; }
    public Date getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(Date fechaInicio) { this.fechaInicio = fechaInicio; }
    public Date getFechaTermino() { return fechaTermino; }
    public void setFechaTermino(Date fechaTermino) { this.fechaTermino = fechaTermino; }
}