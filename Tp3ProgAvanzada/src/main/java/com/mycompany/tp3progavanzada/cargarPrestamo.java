/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.tp3progavanzada;

import com.mycompany.tp3progavanzada.modelo.Prestamo;
import java.util.List;

/**
 *
 * @author franc
 */
public interface cargarPrestamo {
    boolean cargarPrestamo(Prestamo nuevoPrestamo);
    boolean devolverPrestamo(int idPrestamo);
    boolean libroDisp(int idLibro);
    List<Prestamo> listarPrestamos();
    
}
