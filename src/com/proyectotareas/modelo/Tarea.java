/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author Cristofer 2026120
 */

    

package com.proyectotareas.modelo;

public class Tarea {
    private int id;
    private String descripcion;
    private boolean completada;

    public Tarea(int id, String descripcion) {
        this.id = id;
        this.descripcion = descripcion;
        this.completada = false; // Por defecto empieza sin completar
    }

    // Getters y Setters
    public int getId() { return id; }
    public String getDescripcion() { return descripcion; }
    public boolean isCompletada() { return completada; }
    
    public void setCompletada(boolean completada) { 
        this.completada = completada; 
    }

    @Override
    public String toString() {
        String estado = completada ? "[X]" : "[ ]";
        return id + ". " + estado + " " + descripcion;
    }
}