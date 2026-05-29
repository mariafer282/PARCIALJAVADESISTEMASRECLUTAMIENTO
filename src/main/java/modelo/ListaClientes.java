package modelo;

public class ListaClientes {
    private Cliente[] clientes;
    private int contador;

    public ListaClientes() {
        this.clientes = new Cliente[100]; // Capacidad para almacenar empresas
        this.contador = 0;
    }

    public boolean registrarCliente(Cliente c) {
        if (contador < clientes.length) {
            clientes[contador] = c;
            contador++;
            return true;
        }
        return false;
    }

    public Cliente buscarPorEmailYClave(String email, String clave) {
        for (int i = 0; i < contador; i++) {
            if (clientes[i].getEmail().equalsIgnoreCase(email) && clientes[i].getClave().equals(clave)) {
                return clientes[i];
            }
        }
        return null;
    }

    public Cliente[] getClientes() {
        Cliente[] actuales = new Cliente[contador];
        System.arraycopy(clientes, 0, actuales, 0, contador);
        return actuales;
    }
}