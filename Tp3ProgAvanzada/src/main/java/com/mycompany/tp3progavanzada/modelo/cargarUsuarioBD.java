package com.mycompany.tp3progavanzada.modelo;

import com.mycompany.tp3progavanzada.cargarUsuario;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class cargarUsuarioBD implements cargarUsuario {

    String url = "jdbc:mysql://localhost:3306/tp3progavanzada?serverTimezone=UTC";
    String usuario = "root";
    String contrasena = "";

    @Override
    public boolean cargarUsuario(Usuario usuarioCargar) {
        System.out.println("Cargando Usuario....");
        String sql = "INSERT INTO usuarios (nombre, apellido, edad, contrasena, rol) VALUES (?,?,?,?,?)";

        try (Connection conexion = DriverManager.getConnection(url, usuario, contrasena); PreparedStatement consulta = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            consulta.setString(1, usuarioCargar.getNombre());
            consulta.setString(2, usuarioCargar.getApellido());
            consulta.setInt(3, usuarioCargar.getEdad());
            consulta.setString(4, usuarioCargar.getContrasena());
            consulta.setString(5, usuarioCargar.getRol());

            int filasAfectadas = consulta.executeUpdate();

            if (filasAfectadas > 0) {
                try (ResultSet llavesGeneradas = consulta.getGeneratedKeys()) {
                    if (llavesGeneradas.next()) {
                        // Le asignamos el ID generado al objeto
                        usuarioCargar.setId(llavesGeneradas.getInt(1));
                        System.out.println("Base de Datos: Usuario guardado en MySQL con ID: " + usuarioCargar.getId());
                        return true;
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error en la BD al insertar el usuario: " + e.getMessage());
        }
        return false;
    }

    @Override
    public List<Usuario> listarUsuarios() {
        // 1. Creamos la lista vacía
        List<Usuario> listaDeUsuarios = new ArrayList<>();

        // 2. La consulta SQL
        String sql = "SELECT * FROM usuarios";

        try (Connection conexion = DriverManager.getConnection(url, usuario, contrasena); PreparedStatement consulta = conexion.prepareStatement(sql); ResultSet rs = consulta.executeQuery()) {

            // 3. Recorremos los resultados fila por fila
            while (rs.next()) {
                // Asegúrate de que los nombres entre comillas coincidan con tus columnas en MySQL
                int idBD = rs.getInt("id");
                String nombreBD = rs.getString("nombre");
                String apellidoBD = rs.getString("apellido");
                int edadBD = rs.getInt("edad");
                String contrasenaBD = rs.getString("contrasena");
                String rolBD = rs.getString("rol");

                // Creamos el objeto Usuario con los datos extraídos
                Usuario usuarioEncontrado = new Usuario(nombreBD, apellidoBD, contrasenaBD, rolBD, edadBD);
                usuarioEncontrado.setId(idBD);

                // Lo agregamos a la lista
                listaDeUsuarios.add(usuarioEncontrado);
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar los usuarios: " + e.getMessage());
        }

        // 4. Devolvemos la lista llena
        return listaDeUsuarios;
    }

    @Override
    public boolean eliminarUsuario(int idUsuario) {
        String sql = "DELETE FROM usuarios WHERE id = ?";

        try (Connection conexion = DriverManager.getConnection(url, usuario, contrasena); PreparedStatement consulta = conexion.prepareStatement(sql)) {

            // Reemplazamos el '?' con el ID que nos enviaron
            consulta.setInt(1, idUsuario);

            // executeUpdate() devuelve cuántas filas se borraron
            int filasAfectadas = consulta.executeUpdate();

            // Si se borró 1 o más filas, devuelve true. Si devolvió 0, ese ID no existía.
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error en la BD al intentar eliminar el usuario: " + e.getMessage());
            return false;
        }
    }
}
