package com.andrestdev.pruebatecnica_insalud.model.entities;

import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
public class Usuario implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(unique = true,nullable = false)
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

    public Rol getRole() {
        if (persona == null) {
            return Rol.PACIENTE; // Valor por defecto
        }

        // Verificar si la persona tiene un Paciente asociado
        if (persona.getPaciente() != null) {
            return persona.getPaciente().getRol();
        }

        // Verificar si la persona tiene un Empleado asociado
        if (persona.getEmpleado() != null) {
            return persona.getEmpleado().getRol();
        }

        return Rol.PACIENTE; // Por defecto
    }


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + getRole().name()));
    }

    @Override
    public String getPassword() {
        return this.contrasenia;
    }

    @Override
    public String getUsername() {
        return this.usuario;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
