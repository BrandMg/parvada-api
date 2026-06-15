package mx.uaemex.fi.ingsoft2.parvadas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import mx.uaemex.fi.ingsoft2.parvadas.entity.Usuario;
import mx.uaemex.fi.ingsoft2.parvadas.service.UsuarioService;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin("*")
public class UsuarioController {

    @Autowired
    private UsuarioService service;

    @GetMapping
    public List<Usuario> listar() {

        return service.listar();
    }

    @PostMapping
    public Usuario guardar(
            @RequestBody Usuario usuario) {

        return service.guardar(usuario);
    }

    @PutMapping("/{id}")
    public Usuario actualizar(
            @PathVariable("id") Integer id,
            @RequestBody Usuario usuario) {

        return service.actualizar(id, usuario);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable("id") Integer id) {
        service.eliminar(id);
    }
}