package mx.uaemex.fi.ingsoft2.parvadas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import mx.uaemex.fi.ingsoft2.parvadas.entity.Gallinero;
import mx.uaemex.fi.ingsoft2.parvadas.service.GallineroService;

@RestController
@RequestMapping("/gallineros")
@CrossOrigin("*")
public class GallineroController {

    @Autowired
    private GallineroService service;

    @GetMapping
    public List<Gallinero> listar() {
        return service.listar();
    }

    @PostMapping
    public Gallinero guardar(@RequestBody Gallinero gallinero) {
        return service.guardar(gallinero);
    }

    @PutMapping("/{id}")
    public Gallinero actualizar(
            @PathVariable("id") Integer id,
            @RequestBody Gallinero gallinero) {

        return service.actualizar(id, gallinero);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable("id") Integer id) {
        service.eliminar(id);
    }
}