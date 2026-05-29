package modelo;

import java.util.Date;

public class Postulacion {
    private Date fecha; // [cite: 72]
    private boolean convertidoAnulado; // Mapeado del atributo UML 'anulado: boolean' [cite: 73]
    private Date fechaAnulacion; // [cite: 74]
    
    // Asociación interna: Saber a qué oferta específica se postuló
    private Oferta oferta;

    public Postulacion(Oferta oferta) {
        this.fecha = new Date(); // Registra de forma automática la fecha y hora actuales [cite: 30, 34]
        this.convertidoAnulado = false;
        this.oferta = oferta;
    }

    public void registrarAnulacion() {
        this.convertidoAnulado = true;
        this.fechaAnulacion = new Date(); // Fecha y hora de la cancelación
    }

    // Getters y Setters
    public Date getFecha() { return fecha; }
    public boolean isAnulado() { return convertidoAnulado; }
    public Date getFechaAnulacion() { return fechaAnulacion; }
    public Oferta getOferta() { return oferta; }
}