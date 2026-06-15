package mx.uaemex.fi.ingsoft2.parvadas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mx.uaemex.fi.ingsoft2.parvadas.entity.Parvada;
import mx.uaemex.fi.ingsoft2.parvadas.exception.ResourceNotFoundException;
import mx.uaemex.fi.ingsoft2.parvadas.repository.ParvadaRepository;

@Service
public class ParvadaService {

    @Autowired
    private ParvadaRepository repository;

    public List<Parvada> listar() {
        return repository.findAll();
    }

    public Parvada guardar(Parvada parvada) {
        return repository.save(parvada);
    }

    public Parvada buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Parvada no encontrada con id: " + id));
    }

    public Parvada actualizar(Integer id, Parvada parvada) {

        Parvada existente = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Parvada no encontrada con id: " + id));

        existente.setNombre(parvada.getNombre());
        existente.setCantidad(parvada.getCantidad());
        existente.setFechaNacimiento(parvada.getFechaNacimiento());
        existente.setTipoAve(parvada.getTipoAve());
        existente.setGallinero(parvada.getGallinero());

        return repository.save(existente);
    }

    public void eliminar(Integer id) {

        Parvada existente = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Parvada no encontrada con id: " + id));

        repository.delete(existente);
    }
}