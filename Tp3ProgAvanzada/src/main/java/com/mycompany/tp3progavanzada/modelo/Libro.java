/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp3progavanzada.modelo;
import java.time.LocalDate;

/**
 *
 * @author franc
 */
public class Libro {
    private int idLibro;
    private String nombreLibro;
    private LocalDate fechaLanzamientoLibro;
    private int edadRecomendada;

    public Libro(String nombreLibro, LocalDate fechaLanzamientoLibro,int edadRecomendada) {
       
        this.nombreLibro = nombreLibro;
        this.fechaLanzamientoLibro = fechaLanzamientoLibro;
        this.edadRecomendada = edadRecomendada;
    }
    public int getId() { return idLibro; }
    public void setId(int id) { this.idLibro = id; }

    public String getNombreLibro() {
        return nombreLibro;
    }

    public void setNombreLibro(String nombreLibro) {
        this.nombreLibro = nombreLibro;
    }

    public LocalDate getFechaLanzamientoLibro() {
        return fechaLanzamientoLibro;
    }
//verificar esto:
    public void setFechaLanzamientoLibro(LocalDate fechaLanzamientoLibro) {
        this.fechaLanzamientoLibro = fechaLanzamientoLibro;
    }

    public int getEdadRecomendada() {
        return edadRecomendada;
    }

    public void setEdadRecomendada(int edadRecomendada) {
        this.edadRecomendada = edadRecomendada;
    }
    
    
}
