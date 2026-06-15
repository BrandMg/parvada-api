package mx.uaemex.fi.ingsoft2.parvadas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mx.uaemex.fi.ingsoft2.parvadas.entity.Usuario;
import mx.uaemex.fi.ingsoft2.parvadas.exception.ResourceNotFoundException;
import mx.uaemex.fi.ingsoft2.parvadas.repository.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    public List<Usuario> listar() {
        return repository.findAll();
    }

    public Usuario guardar(Usuario usuario) {
        return repository.save(usuario);
    }

    public Usuario buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Usuario no encontrado con id: " + id));
    }

    public void eliminar(Integer id) {
        Usuario existente = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Usuario no encontrado con id: " + id));

        repository.delete(existente);
    }

    public Usuario actualizar(Integer id, Usuario usuario) {
        Usuario existente = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Usuario no encontrado con id: " + id));

        existente.setNombre(usuario.getNombre());
        existente.setApellido1(usuario.getApellido1());
        existente.setApellido2(usuario.getApellido2());
        existente.setCorreo(usuario.getCorreo());
        existente.setCelular(usuario.getCelular());

        return repository.save(existente);
    }
}