package com.andrestdev.pruebatecnica_insalud.model.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import javax.management.relation.Role;

@Entity
public class Paciente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String estado;

    @OneToOne
    @JoinColumn(name = "persona_id", unique = true)
    private Persona persona;

    @OneToOne(mappedBy = "paciente")
    @JsonIgnore
    private Atencion atencion;

    private Rol rol;

    public Paciente() {
    }

    public Paciente(int id, String estado, Persona persona, Atencion atencion, Rol rol) {
        this.id = id;
        this.estado = estado;
        this.persona = persona;
        this.atencion = atencion;
        this.rol = rol;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }

    public Atencion getAtencion() {
        return atencion;
    }

    public void setAtencion(Atencion atencion) {
        this.atencion = atencion;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }
}
