package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

// Importamos los paquetes modelo y vista para interactuar con ellos
import modelo.*;
import vista.MenuPrincipalView;
import vista.EmpresaView;
import vista.PostulanteView;

public class SistemaController implements ActionListener {
    
    // Atributos de las vistas vinculadas
    private MenuPrincipalView menuView;
    private EmpresaView empresaView;
    private PostulanteView postulanteView;
    
    // Atributos de las estructuras colectoras de tipo arreglo
    private ListaClientes listaClientes;
    private ListaPostulantes listaPostulantes;
    
    // Variables de sesión en memoria
    private Cliente clienteAutenticado = null;
    private Postulante postulanteAutenticado = null;
    private Oferta ofertaEnConstruccion = null;

    // Constructor exacto que recibe los 5 parámetros desde ParcialJava
    public SistemaController(MenuPrincipalView menuView, EmpresaView empresaView, PostulanteView postulanteView, 
                             ListaClientes listaClientes, ListaPostulantes listaPostulantes) {
        this.menuView = menuView;
        this.empresaView = empresaView;
        this.postulanteView = postulanteView;
        this.listaClientes = listaClientes;
        this.listaPostulantes = listaPostulantes;
        
        // Enlazar los botones de la Vista Principal
        if (this.menuView.btnModuloEmpresas != null) this.menuView.btnModuloEmpresas.addActionListener(this);
        if (this.menuView.btnModuloPostulantes != null) this.menuView.btnModuloPostulantes.addActionListener(this);
        if (this.menuView.btnSalir != null) this.menuView.btnSalir.addActionListener(this);
        
        // Enlazar los botones del Módulo Empresa (Pestañas)
        if (this.empresaView.btnRegistrarEmpresa != null) this.empresaView.btnRegistrarEmpresa.addActionListener(this);
        if (this.empresaView.btnLoginEmpresa != null) this.empresaView.btnLoginEmpresa.addActionListener(this);
        if (this.empresaView.btnAgregarRequisito != null) this.empresaView.btnAgregarRequisito.addActionListener(this);
        if (this.empresaView.btnPublicarOferta != null) this.empresaView.btnPublicarOferta.addActionListener(this);
        
        // Enlazar los botones del Módulo Postulante (Pestañas)
        if (this.postulanteView.btnRegistrarPostulante != null) this.postulanteView.btnRegistrarPostulante.addActionListener(this);
        if (this.postulanteView.btnLoginPostulante != null) this.postulanteView.btnLoginPostulante.addActionListener(this);
        if (this.postulanteView.btnPostular != null) this.postulanteView.btnPostular.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // --- EVENTOS DE MENÚ PRINCIPAL ---
        if (e.getSource() == menuView.btnModuloEmpresas) {
            empresaView.setLocationRelativeTo(menuView);
            empresaView.setVisible(true);
        } 
        else if (e.getSource() == menuView.btnModuloPostulantes) {
            postulanteView.setLocationRelativeTo(menuView);
            postulanteView.setVisible(true);
            actualizarTablaOfertasGlobales(); // Refrescar puestos de trabajo disponibles
        } 
        else if (e.getSource() == menuView.btnSalir) {
            System.exit(0);