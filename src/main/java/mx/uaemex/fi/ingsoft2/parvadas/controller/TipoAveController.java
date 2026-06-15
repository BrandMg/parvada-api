package mx.uaemex.fi.ingsoft2.parvadas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import mx.uaemex.fi.ingsoft2.parvadas.entity.TipoAve;
import mx.uaemex.fi.ingsoft2.parvadas.service.TipoAveService;

@RestController
@RequestMapping("/tipos-ave")
@CrossOrigin("*")
public class TipoAveController {

    @Autowired
    private TipoAveService service;

    @GetMapping
    public List<TipoAve> listar() {

        return service.listar();
    }

    @PostMapping
    public TipoAve guardar(
            @RequestBody TipoAve tipoAve) {

        return service.guardar(tipoAve);
    }

    @PutMapping("/{id}")
    public TipoAve actualizar(
            @PathVariable("id") Integer id,
            @RequestBody TipoAve tipoAve) {

        return service.actualizar(
                id,
                tipoAve);
    }

    @DeleteMapping("/{id}")
    public void eliminar(
            @PathVariable("id") Integer id) {

        service.eliminar(id);
    }
}