package com.example.clubdb.servicelmpl;

import com.example.clubdb.model.Redenciones;
import com.example.clubdb.repository.RedencionesRepository;
import com.example.clubdb.service.RedencionesService;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class RedencionesServicelmpl  implements  RedencionesService{
    private final RedencionesRepository redencionesRepository;

    public RedencionesServicelmpl(RedencionesRepository redencionesRepository) {
        this.redencionesRepository = redencionesRepository;
    }

    @Override
    public Redenciones create(Redenciones r) { return redencionesRepository.save(r); }

    @Override
    public Redenciones update(Redenciones r) { return redencionesRepository.save(r); }

    @Override
    public Optional<Redenciones> read(Long id) { return redencionesRepository.findById(id); }

    @Override
    public void delete(Long id) { redencionesRepository.deleteById(id); }

    @Override
    public Iterable<Redenciones> readAll() { return redencionesRepository.findAll(); }
}

