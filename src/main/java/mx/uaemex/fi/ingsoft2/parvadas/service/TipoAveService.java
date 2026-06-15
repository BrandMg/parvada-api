package mx.uaemex.fi.ingsoft2.parvadas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mx.uaemex.fi.ingsoft2.parvadas.entity.TipoAve;
import mx.uaemex.fi.ingsoft2.parvadas.exception.ResourceNotFoundException;
import mx.uaemex.fi.ingsoft2.parvadas.repository.TipoAveRepository;

@Service
public class TipoAveService {

    @Autowired
    private TipoAveRepository repository;

    public List<TipoAve> listar() {
        return repository.findAll();
    }

    public TipoAve guardar(TipoAve tipoAve) {
        return repository.save(tipoAve);
    }

    public TipoAve buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Tipo de ave no encontrado con id: " + id));
    }

    public TipoAve actualizar(Integer id, TipoAve tipoAve) {

        TipoAve existente = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Tipo de ave no encontrado con id: " + id));

        existente.setNombre(tipoAve.getNombre());
        existente.setDescripcion(tipoAve.getDescripcion());

        return repository.save(existente);
    }

    public void eliminar(Integer id) {

        TipoAve existente = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Tipo de ave no encontrado con id: " + id));

        repository.delete(existente);
    }
}