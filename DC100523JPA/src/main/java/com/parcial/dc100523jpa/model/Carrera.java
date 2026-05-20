package com.parcial.dc100523jpa.model;

import jakarta.persistence.*;

@Entity
@Table(name = "carrera")
public class Carrera {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;

    // ===== GETTERS Y SETTERS =====

    public Integer getId() {
        return id;
    }

    public String getNombre() {   // 👈 ESTE ES EL QUE TE FALTA
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}