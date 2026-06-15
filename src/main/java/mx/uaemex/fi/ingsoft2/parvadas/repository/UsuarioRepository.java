package mx.uaemex.fi.ingsoft2.parvadas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import mx.uaemex.fi.ingsoft2.parvadas.entity.Usuario;

public interface UsuarioRepository
extends JpaRepository<Usuario, Integer> {

}