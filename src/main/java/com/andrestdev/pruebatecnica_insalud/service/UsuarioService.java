package com.andrestdev.pruebatecnica_insalud.service;

import com.andrestdev.pruebatecnica_insalud.model.entities.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioService {
    public Usuario crearUsuario(Usuario Usuario);
    public Optional<Usuario> obtenerUsuarioPorId(int id);
    public Usuario modificarUsuario(Usuario Usuario);
    public void eliminarUsuario(int id);
    public List<Usuario> listarUsuarios();
}
