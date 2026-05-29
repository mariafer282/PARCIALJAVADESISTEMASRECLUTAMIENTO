package com.mycompany.parcialjava;

// Importaciones corregidas apuntando a las estructuras del proyecto
import modelo.ListaClientes;
import modelo.ListaPostulantes;
import vista.MenuPrincipalView;
import vista.EmpresaView;
import vista.PostulanteView;
import controlador.SistemaController;

public class ParcialJava {
    public static void main(String[] args) {
        // Inicializar las estructuras de datos globales (arreglos colectoras)
        ListaClientes listaClientes = new ListaClientes();
        ListaPostulantes listaPostulantes = new ListaPostulantes();
        
        // Inicializar las 3 vistas del sistema
        MenuPrincipalView menuPrincipal = new MenuPrincipalView();
        EmpresaView empresaView = new EmpresaView();
        PostulanteView postulanteView = new PostulanteView();
        
        // Crear el controlador central encargado de coordinar todo el sistema
        SistemaController controlador = new SistemaController(
            menuPrincipal, empresaView, postulanteView, listaClientes, listaPostulantes
        );
        
        // Mostrar la ventana inicial del programa centrado en la pantalla
        menuPrincipal.setLocationRelativeTo(null);
        menuPrincipal.setVisible(true);
    }
}