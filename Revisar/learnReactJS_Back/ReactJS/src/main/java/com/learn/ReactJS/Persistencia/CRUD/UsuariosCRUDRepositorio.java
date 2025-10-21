package com.learn.ReactJS.Persistencia.CRUD;

import com.learn.ReactJS.Persistencia.Entity.Usuarios;
import org.springframework.data.repository.CrudRepository;

public interface UsuariosCRUDRepositorio extends CrudRepository<Usuarios, Integer> {
}