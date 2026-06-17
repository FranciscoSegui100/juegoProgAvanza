/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp3progavanzada;

import com.mycompany.tp3progavanzada.vista.panelLogin;
import com.mycompany.tp3progavanzada.controlador.LoginController;
import javax.swing.SwingUtilities;

/**
 *
 * @author franc
 */
public class ejecucion{
    public static void main(String[] args) {
        
        //Menu inicioActividades = new Menu();
        //inicioActividades.iniciarMenu();
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                panelLogin login = new panelLogin();
                LoginController controlador = new LoginController(login);
                controlador.iniciar();
            }
        });
   }

}
