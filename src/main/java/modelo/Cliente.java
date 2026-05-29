package modelo;

public class Cliente {
    private String RUC; // [cite: 41]
    private String razonSocial; // [cite: 41]
    private String email; // [cite: 42]
    private String contacto; // [cite: 43]
    private String telefono; // [cite: 44]
    private String clave; // [cite: 45]
    
    // Asociación con Rubro y Arreglo de Ofertas [cite: 7, 48]
    private Rubro rubro;
    private Oferta[] ofertas;
    private int contadorOfertas;

    public Cliente(String RUC, String razonSocial, String email, String contacto, String telefono, String clave, Rubro rubro) {
        this.RUC = RUC;
        this.razonSocial = razonSocial;
        this.email = email;
        this.contacto = contacto;
        this.telefono = telefono;
        this.clave = clave;
        this.rubro = rubro;
        this.ofertas = new Oferta[50]; // Límite de ofertas por empresa cliente
        this.contadorOfertas = 0;
    }

    public boolean agregarOferta(Oferta oferta) { // [cite: 46]
        if (contadorOfertas < ofertas.length) {
            ofertas[contadorOfertas] = oferta;
            contadorOfertas++;
            return true;
        }
        return false;
    }

    public boolean eliminarOferta(Oferta oferta) { // [cite: 47]
        for (int i = 0; i < contadorOfertas; i++) {
            if (ofertas[i] == oferta) {
                for (int j = i; j < contadorOfertas - 1; j++) {
                    ofertas[j] = ofertas[j + 1];
                }
                ofertas[contadorOfertas - 1] = null;
                contadorOfertas--;
                return true;
            }
        }
        return false;
    }

    public Oferta[] getOfertas() { // [cite: 48]
        Oferta[] copiaOfertas = new Oferta[contadorOfertas];
        System.arraycopy(ofertas, 0, copiaOfertas, 0, contadorOfertas);
        return copiaOfertas;
    }

    // Getters y Setters
    public String getRUC() { return RUC; }
    public void setRUC(String RUC) { this.RUC = RUC; }
    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String razonSocial) { this.razonSocial = razonSocial; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getContacto() { return contacto; }
    public void setContacto(String contacto) { this.contacto = contacto; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getClave() { return clave; }
    public void setClave(String clave) { this.clave = clave; }
    public Rubro getRubro() { return rubro; }
    public void setRubro(Rubro rubro) { this.rubro = rubro; }
}