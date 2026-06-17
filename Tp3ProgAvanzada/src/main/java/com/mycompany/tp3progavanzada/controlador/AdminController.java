package com.mycompany.tp3progavanzada.controlador;

import com.mycompany.tp3progavanzada.modelo.CargarLibroBD;
import com.mycompany.tp3progavanzada.modelo.Libro;
import com.mycompany.tp3progavanzada.modelo.Prestamo;
import com.mycompany.tp3progavanzada.modelo.PrestamoDB;
import com.mycompany.tp3progavanzada.modelo.Usuario;
import com.mycompany.tp3progavanzada.modelo.cargarUsuarioBD;
import com.mycompany.tp3progavanzada.vista.panelAdmin;
import com.mycompany.tp3progavanzada.vista.panelLogin;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class AdminController {
    private panelAdmin vista;
    private CargarLibroBD libroBD;
    private cargarUsuarioBD usuarioBD;
    private PrestamoDB prestamoBD;

    public AdminController(panelAdmin vista) {
        this.vista = vista;
        this.libroBD = new CargarLibroBD();
        this.usuarioBD = new cargarUsuarioBD();
        this.prestamoBD = new PrestamoDB();

        this.vista.getBtnCargarLibro().addActionListener(e -> cargarLibro());
        this.vista.getBtnCargarUsuario().addActionListener(e -> cargarUsuario());
        this.vista.getBtnCargarPrestamo().addActionListener(e -> cargarPrestamo());
        this.vista.getBtnVerPrestamos().addActionListener(e -> verPrestamos());
        this.vista.getBtnEliminarUsuario().addActionListener(e -> eliminarUsuario());
        this.vista.getBtnEliminarLibro().addActionListener(e -> eliminarLibro());
        this.vista.getBtnEliminarPrestamo().addActionListener(e -> eliminarPrestamo());
        this.vista.getBtnVolver().addActionListener(e -> volverLogin());
    }

    private void volverLogin() {
        vista.dispose();
        panelLogin login = new panelLogin();
        LoginController controlador = new LoginController(login);
        controlador.iniciar();
    }

    private void cargarLibro() {
        try {
            String nombre = JOptionPane.showInputDialog(vista, "Nombre del libro:");
            if (nombre == null || nombre.trim().isEmpty()) return;
            
            String fechaStr = JOptionPane.showInputDialog(vista, "Fecha de lanzamiento (DD/MM/AAAA):");
            if (fechaStr == null || fechaStr.trim().isEmpty()) return;
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate fecha = LocalDate.parse(fechaStr, formatter);
            
            String edadStr = JOptionPane.showInputDialog(vista, "Edad recomendada:");
            if (edadStr == null || edadStr.trim().isEmpty()) return;
            int edad = Integer.parseInt(edadStr);
            if (edad <= 0 || edad > 100) {
                JOptionPane.showMessageDialog(vista, "La edad recomendada debe ser mayor a 0 y menor a 100.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Libro libro = new Libro(nombre.trim(), fecha, edad);
            libroBD.guardarLibro(libro);
            JOptionPane.showMessageDialog(vista, "Libro cargado exitosamente.");
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(vista, "Formato de fecha inválido. Use DD/MM/AAAA", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "La edad debe ser un número.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista, "Error al cargar libro.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cargarUsuario() {
        try {
            String nombre = JOptionPane.showInputDialog(vista, "Nombre del usuario:");
            if (nombre == null || nombre.trim().isEmpty()) return;
            if (!nombre.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$") || nombre.trim().length() < 2) {
                JOptionPane.showMessageDialog(vista, "El nombre debe contener solo letras y tener al menos 2 caracteres.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            String apellido = JOptionPane.showInputDialog(vista, "Apellido del usuario:");
            if (apellido == null || apellido.trim().isEmpty()) return;
            if (!apellido.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$") || apellido.trim().length() < 2) {
                JOptionPane.showMessageDialog(vista, "El apellido debe contener solo letras y tener al menos 2 caracteres.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            String edadStr = JOptionPane.showInputDialog(vista, "Edad:");
            if (edadStr == null || edadStr.trim().isEmpty()) return;
            int edad = Integer.parseInt(edadStr);
            if (edad <= 0 || edad > 120) {
                JOptionPane.showMessageDialog(vista, "La edad debe ser mayor a 0 y menor a 120.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            String contrasena = JOptionPane.showInputDialog(vista, "Contraseña:");
            if (contrasena == null || contrasena.trim().isEmpty()) return;
            if (contrasena.trim().length() < 6) {
                JOptionPane.showMessageDialog(vista, "La contraseña debe tener un mínimo de 6 caracteres.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            String rol = JOptionPane.showInputDialog(vista, "Rol (admin/usuario):");
            if (rol == null || rol.trim().isEmpty()) return;
            rol = rol.trim().toLowerCase();
            if (!rol.equals("admin") && !rol.equals("usuario")) {
                JOptionPane.showMessageDialog(vista, "El rol debe ser 'admin' o 'usuario'.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Usuario usuario = new Usuario(nombre.trim(), apellido.trim(), contrasena.trim(), rol, edad);
            if (usuarioBD.cargarUsuario(usuario)) {
                JOptionPane.showMessageDialog(vista, "Usuario cargado exitosamente.");
            } else {
                JOptionPane.showMessageDialog(vista, "Error al cargar usuario. Verifique la BD.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "La edad debe ser un número.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista, "Error al cargar usuario.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cargarPrestamo() {
        try {
            String idUsuarioStr = JOptionPane.showInputDialog(vista, "ID del Usuario:");
            if (idUsuarioStr == null || idUsuarioStr.trim().isEmpty()) return;
            int idUsuario = Integer.parseInt(idUsuarioStr);
            if (idUsuario <= 0) {
                JOptionPane.showMessageDialog(vista, "El ID del usuario debe ser mayor a 0.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            String idLibroStr = JOptionPane.showInputDialog(vista, "ID del Libro:");
            if (idLibroStr == null || idLibroStr.trim().isEmpty()) return;
            int idLibro = Integer.parseInt(idLibroStr);
            if (idLibro <= 0) {
                JOptionPane.showMessageDialog(vista, "El ID del libro debe ser mayor a 0.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (!prestamoBD.libroDisp(idLibro)) {
                JOptionPane.showMessageDialog(vista, "El libro ya se encuentra prestado.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Prestamo prestamo = new Prestamo(idUsuario, idLibro, java.time.LocalDateTime.now());
            if (prestamoBD.cargarPrestamo(prestamo)) {
                JOptionPane.showMessageDialog(vista, "Préstamo realizado exitosamente.");
            } else {
                JOptionPane.showMessageDialog(vista, "No se pudo realizar el préstamo.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "El ID debe ser un número.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista, "Error al cargar préstamo.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void verPrestamos() {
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
    
    ///sie l texto del prestamo es largo esta funcion permite mostrarlo completo
    private void mostrarTextoLargo(String titulo, String texto) {
        JTextArea textArea = new JTextArea(texto);
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new java.awt.Dimension(400, 300));
        JOptionPane.showMessageDialog(vista, scrollPane, titulo, JOptionPane.INFORMATION_MESSAGE);
    }

    private void eliminarUsuario() {
        try {
            String idStr = JOptionPane.showInputDialog(vista, "ID del Usuario a eliminar:");
            if (idStr == null || idStr.trim().isEmpty()) return;
            int id = Integer.parseInt(idStr);
            if (id <= 0) {
                JOptionPane.showMessageDialog(vista, "El ID debe ser mayor a 0.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (usuarioBD.eliminarUsuario(id)) {
                JOptionPane.showMessageDialog(vista, "Usuario eliminado.");
            } else {
                JOptionPane.showMessageDialog(vista, "No se encontró el usuario.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(vista, "ID inválido.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarLibro() {
        try {
            String idStr = JOptionPane.showInputDialog(vista, "ID del Libro a eliminar:");
            if (idStr == null || idStr.trim().isEmpty()) return;
            int id = Integer.parseInt(idStr);
            if (id <= 0) {
                JOptionPane.showMessageDialog(vista, "El ID debe ser mayor a 0.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (libroBD.eliminarLibro(id)) {
                JOptionPane.showMessageDialog(vista, "Libro eliminado.");
            } else {
                JOptionPane.showMessageDialog(vista, "No se encontró el libro.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(vista, "ID inválido.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarPrestamo() {
        try {
            String idStr = JOptionPane.showInputDialog(vista, "ID del Préstamo a devolver/eliminar:");
            if (idStr == null || idStr.trim().isEmpty()) return;
            int id = Integer.parseInt(idStr);
            if (id <= 0) {
                JOptionPane.showMessageDialog(vista, "El ID debe ser mayor a 0.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (prestamoBD.devolverPrestamo(id)) {
                JOptionPane.showMessageDialog(vista, "Préstamo devuelto/eliminado.");
            } else {
                JOptionPane.showMessageDialog(vista, "No se encontró el préstamo.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(vista, "ID inválido.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
