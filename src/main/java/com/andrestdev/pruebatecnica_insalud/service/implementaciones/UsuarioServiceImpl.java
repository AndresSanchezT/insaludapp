package com.andrestdev.pruebatecnica_insalud.service.implementaciones;

import com.andrestdev.pruebatecnica_insalud.model.entities.Usuario;
import com.andrestdev.pruebatecnica_insalud.model.repositories.UsuarioRepository;
import com.andrestdev.pruebatecnica_insalud.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public Usuario crearUsuario(Usuario Usuario) {
        return usuarioRepository.save(Usuario);
    }

    @Override
    public Optional<Usuario> obtenerUsuarioPorId(int id) {
        return usuarioRepository.findById(id);
    }

    @Override
    public Usuario modificarUsuario(Usuario Usuario) {
        return usuarioRepository.save(Usuario);
    }

    @Override
    public void eliminarUsuario(int id) {
        usuarioRepository.deleteById(id);
    }

    @Override
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }
}
