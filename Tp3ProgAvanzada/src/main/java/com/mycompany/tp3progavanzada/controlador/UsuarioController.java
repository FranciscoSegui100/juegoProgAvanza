package com.mycompany.tp3progavanzada.controlador;

import com.mycompany.tp3progavanzada.modelo.CargarLibroBD;
import com.mycompany.tp3progavanzada.modelo.Libro;
import com.mycompany.tp3progavanzada.modelo.Prestamo;
import com.mycompany.tp3progavanzada.modelo.PrestamoDB;
import com.mycompany.tp3progavanzada.vista.panelUsuario;
import com.mycompany.tp3progavanzada.vista.panelLogin;
import com.mycompany.tp3progavanzada.controlador.LoginController;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class UsuarioController {
    private panelUsuario vista;
    private CargarLibroBD libroBD;
    private PrestamoDB prestamoBD;

    public UsuarioController(panelUsuario vista) {
        this.vista = vista;
        this.libroBD = new CargarLibroBD();
        this.prestamoBD = new PrestamoDB();

        this.vista.getBtnConsultarLibros().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                consultarLibros();
            }
        });

        this.vista.getBtnConsultarPrestamos().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                consultarPrestamos();
            }
        });

        this.vista.getBtnVolver().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                volverLogin();
            }
        });
    }

    private void volverLogin() {
        vista.dispose();
        panelLogin login = new panelLogin();
        LoginController controlador = new LoginController(login);
        controlador.iniciar();
    }

    private void consultarLibros() {
        List<Libro> libros = libroBD.listarLibros();
        if (libros.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "No hay libros registrados.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (Libro l : libros) {
            sb.append("ID: ").append(l.getId()).append(" | Nombre: ").append(l.getNombreLibro())
              .append(" | Fecha: ").append(l.getFechaLanzamientoLibro())
              .append(" | Edad: ").append(l.getEdadRecomendada()).append("\n");
        }
        mostrarTextoLargo("Libros Registrados", sb.toString());
    }

    private void consultarPrestamos() {
        List<Prestamo> prestamos = prestamoBD.listarPrestamos();
        if (prestamos.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "No hay préstamos registrados.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (Prestamo p : prestamos) {
            sb.append("ID Préstamo: ").append(p.getIdPrestamo())
              .append(" | ID Usuario: ").append(p.getIdUsuario())
              .append(" | ID Libro: ").append(p.getIdLibro())
              .append(" | Fecha: ").append(p.getFechaPrestamo()).append("\n");
        }
        mostrarTextoLargo("Préstamos Registrados", sb.toString());
    }
    
    private void mostrarTextoLargo(String titulo, String texto) {
        JTextArea textArea = new JTextArea(texto);
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new java.awt.Dimension(400, 300));
        JOptionPane.showMessageDialog(vista, scrollPane, titulo, JOptionPane.INFORMATION_MESSAGE);
    }
}
