package com.andrestdev.pruebatecnica_insalud.model.entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;


@Entity
public class Atencion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private LocalDateTime fecha;
    private String motivo;

    @OneToOne
    @JoinColumn(name = "paciente_id")
    private Paciente paciente;

    @OneToOne
    @JoinColumn(name = "empleado_id")
    private Empleado empleado;

    private EstadoAtencion estado;

    public Atencion() {
    }

    public Atencion(int id, LocalDateTime fecha, String motivo, Paciente paciente, Empleado empleado, EstadoAtencion  estado) {
        this.id = id;
        this.fecha = fecha;
        this.motivo = motivo;
        this.paciente = paciente;
        this.empleado = empleado;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    public EstadoAtencion  getEstado() {
        return estado;
    }

    public void setEstado(EstadoAtencion  estado) {
        this.estado = estado;
    }
}
