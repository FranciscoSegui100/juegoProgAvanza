/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.tp3progavanzada;

import com.mycompany.tp3progavanzada.modelo.Usuario;
import java.util.List;

/**
 *
 * @author franc
 */
public interface cargarUsuario {
    boolean cargarUsuario(Usuario usuarioCargar);
    boolean eliminarUsuario(int idUsario);
    List <Usuario> listarUsuarios();
    
}
