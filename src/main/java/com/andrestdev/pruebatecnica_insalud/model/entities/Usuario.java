package com.andrestdev.pruebatecnica_insalud.model.entities;

import jakarta.persistence.*;

@Entity
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String usuario;
    private String contrasenia;

    @OneToOne
    @JoinColumn(name = "persona_id", unique = true)
    private Persona persona;

    public Usuario() {}

    public Usuario(int id, String usuario, String contrasenia, Persona persona) {
        this.id = id;
        this.usuario = usuario;
        this.contrasenia = contrasenia;
        this.persona = persona;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }
}
