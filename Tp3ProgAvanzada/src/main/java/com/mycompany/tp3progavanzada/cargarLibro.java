/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.tp3progavanzada;

import com.mycompany.tp3progavanzada.modelo.Libro;
import java.util.List;

/**
 *
 * @author franc
 */
public interface cargarLibro {
    void guardarLibro(Libro libroCargar);
    boolean eliminarLibro(int idLibro);

    List<Libro> listarLibros();
    
}
