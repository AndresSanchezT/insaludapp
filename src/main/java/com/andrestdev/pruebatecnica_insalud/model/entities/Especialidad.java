package com.andrestdev.pruebatecnica_insalud.model.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Especialidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nombre;
    private String estado;

    @ManyToMany(mappedBy = "especialidades")
    @JsonIgnore
    private List<Empleado> medicos = new ArrayList<Empleado>();

    public Especialidad() {
    }

    public Especialidad(int id, String nombre, String estado, List<Empleado> medicos) {
        this.id = id;
        this.nombre = nombre;
        this.estado = estado;
        this.medicos = medicos;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public List<Empleado> getMedicos() {
        return medicos;
    }

    public void setMedicos(List<Empleado> medicos) {
        this.medicos = medicos;
    }
}
