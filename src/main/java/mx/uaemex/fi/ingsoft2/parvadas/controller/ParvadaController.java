package mx.uaemex.fi.ingsoft2.parvadas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import mx.uaemex.fi.ingsoft2.parvadas.entity.Parvada;
import mx.uaemex.fi.ingsoft2.parvadas.service.ParvadaService;

@RestController
@RequestMapping("/parvadas")
@CrossOrigin("*")
public class ParvadaController {

    @Autowired
    private ParvadaService service;

    @GetMapping
    public List<Parvada> listar() {
        return service.listar();
    }

    @PostMapping
    public Parvada guardar(@RequestBody Parvada parvada) {
        return service.guardar(parvada);
    }

    @PutMapping("/{id}")
    public Parvada actualizar(
            @PathVariable("id") Integer id,
            @RequestBody Parvada parvada) {

        return service.actualizar(id, parvada);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable("id") Integer id) {
        service.eliminar(id);
    }
}