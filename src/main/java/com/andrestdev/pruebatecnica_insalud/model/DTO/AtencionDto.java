package com.andrestdev.pruebatecnica_insalud.model.DTO;

import java.time.LocalDateTime;

public class AtencionDto {

    private int id;
    private LocalDateTime fecha;
    private String motivo;
    private String pacienteNombre;
    private String empleadoNombre;
    private String estado;

    public AtencionDto() {
    }

    public AtencionDto(int id, LocalDateTime fecha, String motivo, String pacienteNombre, String empleadoNombre, String estado) {
        this.id = id;
        this.fecha = fecha;
        this.motivo = motivo;
        this.pacienteNombre = pacienteNombre;
        this.empleadoNombre = empleadoNombre;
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

    public String getPacienteNombre() {
        return pacienteNombre;
    }

    public void setPacienteNombre(String pacienteNombre) {
        this.pacienteNombre = pacienteNombre;
    }

    public String getEmpleadoNombre() {
        return empleadoNombre;
    }

    public void setEmpleadoNombre(String empleadoNombre) {
        this.empleadoNombre = empleadoNombre;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
