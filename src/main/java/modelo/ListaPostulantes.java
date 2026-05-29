package modelo;

public class ListaPostulantes {
    private Postulante[] postulantes;
    private int contador;

    public ListaPostulantes() {
        this.postulantes = new Postulante[200]; // Capacidad para almacenar candidatos
        this.contador = 0;
    }

    public boolean registrarPostulante(Postulante p) {
        if (contador < postulantes.length) {
            postulantes[contador] = p;
            contador++;
            return true;
        }
        return false;
    }

    public Postulante buscarPorEmailYClave(String email, String clave) {
        for (int i = 0; i < contador; i++) {
            if (postulantes[i].getEmail().equalsIgnoreCase(email) && postulantes[i].getClave().equals(clave)) {
                return postulantes[i];
            }
        }
        return null;
    }

    public Postulante[] getPostulantes() {
        Postulante[] actuales = new Postulante[contador];
        System.arraycopy(postulantes, 0, actuales, 0, contador);
        return actuales;
    }
}