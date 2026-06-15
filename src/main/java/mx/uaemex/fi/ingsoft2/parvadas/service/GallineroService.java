package mx.uaemex.fi.ingsoft2.parvadas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mx.uaemex.fi.ingsoft2.parvadas.entity.Gallinero;
import mx.uaemex.fi.ingsoft2.parvadas.exception.ResourceNotFoundException;
import mx.uaemex.fi.ingsoft2.parvadas.repository.GallineroRepository;

@Service
public class GallineroService {

    @Autowired
    private GallineroRepository repository;

    public List<Gallinero> listar() {
        return repository.findAll();
    }

    public Gallinero guardar(Gallinero gallinero) {
        return repository.save(gallinero);
    }

    public Gallinero buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Gallinero no encontrado con id: " + id));
    }

    public Gallinero actualizar(Integer id, Gallinero gallinero) {

        Gallinero existente = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Gallinero no encontrado con id: " + id));

        existente.setNombre(gallinero.getNombre());
        existente.setCapacidad(gallinero.getCapacidad());
        existente.setUbicacion(gallinero.getUbicacion());

        return repository.save(existente);
    }

    public void eliminar(Integer id) {

        Gallinero existente = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Gallinero no encontrado con id: " + id));

        repository.delete(existente);
    }
}