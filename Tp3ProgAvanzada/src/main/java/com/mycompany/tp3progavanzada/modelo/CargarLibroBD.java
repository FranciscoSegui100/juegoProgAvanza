/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp3progavanzada.modelo;

import com.mycompany.tp3progavanzada.cargarLibro;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author franc
 */
public class CargarLibroBD implements cargarLibro {

    String url = "jdbc:mysql://localhost:3306/tp3progavanzada?serverTimezone=UTC";
    String usuario = "root";
    String contrasena = "";

    @Override
    public void guardarLibro(Libro libroCargar) {
        System.out.println("Cargando Libro....");
        String sql = "INSERT INTO LIBROS (nombreLibro, fechaLanzamientoLibro,edadRecomendada) VALUES (?, ?, ?)";
        try (Connection conexion = DriverManager.getConnection(url, usuario, contrasena);
             PreparedStatement consulta = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            consulta.setString(1, libroCargar.getNombreLibro());
            consulta.setObject(2,libroCargar.getFechaLanzamientoLibro());
            consulta.setInt(3, libroCargar.getEdadRecomendada()); 


            int filasAfectadas = consulta.executeUpdate();

            if (filasAfectadas > 0) {
                try (ResultSet llavesGeneradas = consulta.getGeneratedKeys()) {
                    if (llavesGeneradas.next()) {
                        // Le asignamos el ID generado al objeto
                        libroCargar.setId(llavesGeneradas.getInt(1));
                        System.out.println("Base de Datos: Libro guardado en MySQL con ID: " + libroCargar.getId());
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error en la BD al insertar: " + e.getMessage());
        }

    }

    @Override
    public List<Libro> listarLibros() {
        List<Libro> listaDeLibros = new ArrayList<>();
        String sql = "SELECT * FROM libros"; 

        try (Connection conexion = DriverManager.getConnection(url, usuario, contrasena);
             PreparedStatement consulta = conexion.prepareStatement(sql);
             ResultSet rs = consulta.executeQuery()) { 
            
            
            while (rs.next()) {
                // a) Extraemos los datos de la fila actual usando el nombre de la columna en MySQL
                int idBD = rs.getInt("idLibro");
                String nombreBD = rs.getString("nombreLibro");
                LocalDate fechaBD = rs.getObject("fechaLanzamientoLibro", LocalDate.class); 
                int edadBD = rs.getInt("edadRecomendada"); 

                // b) Creamos un objeto Libro con esos datos
                Libro libroEncontrado = new Libro(nombreBD, fechaBD, edadBD);
                libroEncontrado.setId(idBD); // Le seteamos su ID original

                // c) Lo metemos a la lista
                listaDeLibros.add(libroEncontrado);
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar los libros: " + e.getMessage());
        }
        
        return listaDeLibros;
    
    }

    @Override
    public boolean eliminarLibro(int idLibro) {
        String sql = "DELETE FROM LIBROS WHERE idLibro = ?";
        
        try(Connection conexion = DriverManager.getConnection(url, usuario, contrasena); PreparedStatement consulta = conexion.prepareStatement(sql) ){
            
            consulta.setInt(1, idLibro);
            int filasAfectadas = consulta.executeUpdate();

            // Si se borró 1 o más filas, devuelve true. Si devolvió 0, ese ID no existía.
            return filasAfectadas > 0;
        }catch(SQLException e){
            System.out.println("Error al eliminar libro de la BD");
            return false;
        }
        
    }
   
}
