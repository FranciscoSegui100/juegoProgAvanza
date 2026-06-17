package com.mycompany.tp3progavanzada.modelo;

import com.mycompany.tp3progavanzada.cargarPrestamo;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PrestamoDB implements cargarPrestamo {
    String url = "jdbc:mysql://localhost:3306/tp3progavanzada?serverTimezone=UTC";
    String usuario = "root";
    String contrasena = "";

    @Override
    public boolean cargarPrestamo(Prestamo nuevoPrestamo) {
        System.out.println("Cargando Prestamo....");
        String sql = "INSERT INTO PRESTAMO (idUsuario, idLibro, fechaPrestamo) VALUES (?,?,?) ";
        try (Connection conexion = DriverManager.getConnection(url, usuario, contrasena); 
             PreparedStatement consulta = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            consulta.setInt(1, nuevoPrestamo.getIdUsuario());
            consulta.setInt(2, nuevoPrestamo.getIdLibro());
            consulta.setObject(3, LocalDateTime.now());

            int filasAfectadas = consulta.executeUpdate();

            if (filasAfectadas > 0) {
                try (ResultSet llavesGeneradas = consulta.getGeneratedKeys()) {
                    if (llavesGeneradas.next()) {
                        nuevoPrestamo.setIdPrestamo(llavesGeneradas.getInt(1));
                        System.out.println("Base de Datos: Préstamo guardado en MySQL con ID: " + nuevoPrestamo.getIdPrestamo());
                    }
                }
                return true; 
            }
            return false;

        } catch (SQLException e) {
            System.out.println("Error en la BD al insertar: " + e.getMessage());
            return false; 
        }
    }

    @Override
    public List<Prestamo> listarPrestamos() {
        List<Prestamo> listaDePrestamos = new ArrayList<>();
        String sql = "SELECT * FROM PRESTAMO"; 

        try (Connection conexion = DriverManager.getConnection(url, usuario, contrasena);
             PreparedStatement consulta = conexion.prepareStatement(sql);
             ResultSet rs = consulta.executeQuery()) { 

            while (rs.next()) {
                // CORRECCIÓN PARA EL ID = 0: Traemos el ID real del préstamo
                int idPrestamo = rs.getInt("idPrestamo"); 
                int usuarioDB = rs.getInt("idUsuario");
                int idLibro = rs.getInt("idLibro");
                LocalDateTime fechaPrestamo = rs.getTimestamp("fechaPrestamo").toLocalDateTime(); 

                // Creamos el objeto en el orden correcto de tu constructor estándar (Usuario, Libro, Fecha)
                Prestamo prestamoEncontrado = new Prestamo(usuarioDB, idLibro, fechaPrestamo);
                
                // LE ASIGNAMOS EL ID RECUPERADO
                prestamoEncontrado.setIdPrestamo(idPrestamo); 

                listaDePrestamos.add(prestamoEncontrado);
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar los prestamos: " + e.getMessage());
        }

        return listaDePrestamos;
    }

    @Override
    public boolean devolverPrestamo(int idPrestamo) {
        String sql = "DELETE FROM prestamo WHERE idPrestamo = ?";
        try (Connection conexion = DriverManager.getConnection(url, usuario, contrasena);
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setInt(1, idPrestamo);
            int filasAfectadas = consulta.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error en la BD al intentar eliminar el préstamo: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean libroDisp(int idLibro){
        String sql = "SELECT COUNT(*) FROM PRESTAMO WHERE idLibro = ?";
        try (Connection conexion = DriverManager.getConnection(url, usuario, contrasena);
             PreparedStatement consulta = conexion.prepareStatement(sql)) {
             
            consulta.setInt(1, idLibro);
            try (ResultSet rs = consulta.executeQuery()) {
                if (rs.next()) {
                    int cantidad = rs.getInt(1);
                    return cantidad == 0; 
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al verificar la disponibilidad del libro: " + e.getMessage());
        }
        return false;
    }
}
