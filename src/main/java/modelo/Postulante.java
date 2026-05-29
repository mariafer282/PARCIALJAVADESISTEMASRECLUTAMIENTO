package modelo;

import java.util.Date;

public class Postulante {
    private String email; // [cite: 49]
    private String nombres; // [cite: 49]
    private String apellidos; // [cite: 49]
    private String direccion; // [cite: 50]
    private Date nacimiento; // [cite: 51]
    private String clave; // [cite: 52]
    
    // Asociaciones con Grado de Estudio y Arreglo de Postulaciones [cite: 7, 55]
    private GradoEstudio gradoEstudio;
    private Postulacion[] postulaciones;
    private int contadorPostulaciones;

    public Postulante(String email, String nombres, String apellidos, String direccion, Date nacimiento, String clave) {
        this.email = email;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.direccion = direccion;
        this.nacimiento = nacimiento;
        this.clave = clave;
        this.postulaciones = new Postulacion[100]; // Permite postulación ilimitada controlada por espacio [cite: 29, 34]
        this.contadorPostulaciones = 0;
    }

    public boolean asignarGradoEstudio(GradoEstudio grado) { // [cite: 53]
        this.gradoEstudio = grado;
        return true;
    }

    public boolean postular(Oferta oferta) { // [cite: 54]
        if (contadorPostulaciones < postulaciones.length) {
            postulaciones[contadorPostulaciones] = new Postulacion(oferta);
            contadorPostulaciones++;
            return true;
        }
        return false;
    }

    public boolean anularPostulacion(Postulacion postulacion) { // [cite: 55]
        for (int i = 0; i < contadorPostulaciones; i++) {
            if (postulaciones[i] == postulacion) {
                postulaciones[i].registrarAnulacion();
                return true;
            }
        }
        return false;
    }

    public Postulacion[] getPostulaciones() { // [cite: 55]
        Postulacion[] copiaPostulaciones = new Postulacion[contadorPostulaciones];
        System.arraycopy(postulaciones, 0, copiaPostulaciones, 0, contadorPostulaciones);
        return copiaPostulaciones;
    }

    // Getters y Setters
    public String getEmail() { return email; }
    public String getClave() { return clave; }
    public String getNombres() { return nombres; }
    public String getApellidos() { return apellidos; }
    public String getDireccion() { return direccion; }
    public Date getNacimiento() { return nacimiento; }
    public GradoEstudio getGradoEstudio() { return gradoEstudio; }
}