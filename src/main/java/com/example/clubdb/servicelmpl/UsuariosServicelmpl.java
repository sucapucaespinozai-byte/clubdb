package com.example.clubdb.servicelmpl;

import com.example.clubdb.model.Usuarios;
import com.example.clubdb.repository.UsuariosRepository;
import com.example.clubdb.service.UsuariosService;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UsuariosServicelmpl implements UsuariosService{
    private final UsuariosRepository usuariosRepository;

    public UsuariosServicelmpl(UsuariosRepository usuariosRepository) {
        this.usuariosRepository = usuariosRepository;
    }

    @Override
    public Usuarios create(Usuarios u) { return usuariosRepository.save(u); }

    @Override
    public Usuarios update(Usuarios u) { return usuariosRepository.save(u); }

    @Override
    public Optional<Usuarios> read(Long id) { return usuariosRepository.findById(id); }

    @Override
    public void delete(Long id) { usuariosRepository.deleteById(id); }

    @Override
    public Iterable<Usuarios> readAll() { return usuariosRepository.findAll(); }
}