package com.mycompany.tp3progavanzada.controlador;

import com.mycompany.tp3progavanzada.modelo.Usuario;
import com.mycompany.tp3progavanzada.modelo.cargarUsuarioBD;
import com.mycompany.tp3progavanzada.vista.panelLogin;
import com.mycompany.tp3progavanzada.vista.panelAdmin;
import com.mycompany.tp3progavanzada.vista.panelUsuario;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;

public class LoginController {

    private panelLogin vistaLogin;
    private cargarUsuarioBD usuarioBD;

    public LoginController(panelLogin vistaLogin) {
        this.vistaLogin = vistaLogin;
        this.usuarioBD = new cargarUsuarioBD();
        
        this.vistaLogin.getBtnIngresar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                autenticar();
            }
        });
        
        this.vistaLogin.getBtnRegistrar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registrarUsuario();
            }
        });
    }

    public void iniciar() {
        vistaLogin.setLocationRelativeTo(null);
        vistaLogin.setVisible(true);
    }
    
    private void registrarUsuario() {
        try {
            String nombre = JOptionPane.showInputDialog(vistaLogin, "Nombre del usuario:");
            if (nombre == null || nombre.trim().isEmpty()) return;
            if (!nombre.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$") || nombre.trim().length() < 2) {
                JOptionPane.showMessageDialog(vistaLogin, "El nombre debe contener solo letras y tener al menos 2 caracteres.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            String apellido = JOptionPane.showInputDialog(vistaLogin, "Apellido del usuario:");
            if (apellido == null || apellido.trim().isEmpty()) return;
            if (!apellido.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$") || apellido.trim().length() < 2) {
                JOptionPane.showMessageDialog(vistaLogin, "El apellido debe contener solo letras y tener al menos 2 caracteres.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            String edadStr = JOptionPane.showInputDialog(vistaLogin, "Edad:");
            if (edadStr == null || edadStr.trim().isEmpty()) return;
            int edad = Integer.parseInt(edadStr);
            if (edad <= 0 || edad > 120) {
                JOptionPane.showMessageDialog(vistaLogin, "La edad debe ser un número válido mayor a 0 y menor a 120.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            String contrasena = JOptionPane.showInputDialog(vistaLogin, "Contraseña:");
            if (contrasena == null || contrasena.trim().isEmpty()) return;
            if (contrasena.trim().length() < 6) {
                JOptionPane.showMessageDialog(vistaLogin, "La contraseña debe tener un mínimo de 6 caracteres.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Usuario usuario = new Usuario(nombre.trim(), apellido.trim(), contrasena.trim(), "usuario", edad);
            boolean exito = usuarioBD.cargarUsuario(usuario);
            if (exito) {
                JOptionPane.showMessageDialog(vistaLogin, "Usuario registrado exitosamente. Ahora puede iniciar sesión.");
            } else {
                JOptionPane.showMessageDialog(vistaLogin, "Error al registrar: verifique que la tabla en la BD sea correcta.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vistaLogin, "La edad debe ser un número.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vistaLogin, "Error inesperado al registrar usuario.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void autenticar() {
        String nombre = vistaLogin.getTxtNombre().getText();
        String apellido = vistaLogin.getTxtApellido().getText();
        String contrasena = new String(vistaLogin.getTxtContrasena().getPassword());
        
        if (nombre.trim().isEmpty() || apellido.trim().isEmpty() || contrasena.trim().isEmpty()) {
            JOptionPane.showMessageDialog(vistaLogin, "Por favor complete todos los campos.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        List<Usuario> usuarios = usuarioBD.listarUsuarios();
        Usuario usuarioLogueado = null;
        
        for (Usuario u : usuarios) {
            // Verificación segura ante posibles nulos en la BD
            boolean coinciden = u.getNombre() != null && u.getNombre().trim().equalsIgnoreCase(nombre.trim()) &&
                                u.getApellido() != null && u.getApellido().trim().equalsIgnoreCase(apellido.trim()) &&
                                u.getContrasena() != null && u.getContrasena().trim().equals(contrasena.trim());
            if (coinciden) {
                usuarioLogueado = u;
                break;
            }
        }
        
        if (usuarioLogueado == null) {
            JOptionPane.showMessageDialog(vistaLogin, "Credenciales incorrectas.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Autenticado, chequeamos rol
        String rol = usuarioLogueado.getRol() != null ? usuarioLogueado.getRol().toLowerCase() : "";
        
        if (rol.equals("admin") || rol.equals("administrador")) {
            abrirPanelAdmin();
        } else {
            // Asumimos que cualquier otro rol (o "usuario") va al panel de usuario
            abrirPanelUsuario();
        }
    }

    private void abrirPanelAdmin() {
        panelAdmin vistaAdmin = new panelAdmin();
        AdminController adminController = new AdminController(vistaAdmin);
        vistaAdmin.setLocationRelativeTo(null);
        vistaAdmin.setVisible(true);
        vistaLogin.dispose();
    }

    private void abrirPanelUsuario() {
        panelUsuario vistaUsuario = new panelUsuario();
        UsuarioController usuarioController = new UsuarioController(vistaUsuario);
        vistaUsuario.setLocationRelativeTo(null);
        vistaUsuario.setVisible(true);
        vistaLogin.dispose();
    }
}
