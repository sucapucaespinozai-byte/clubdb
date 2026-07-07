package com.example.clubdb.repository;

import com.example.clubdb.model.Usuarios;
import org.springframework.data.repository.CrudRepository;

public interface UsuariosRepository extends CrudRepository<Usuarios, Long> {
}