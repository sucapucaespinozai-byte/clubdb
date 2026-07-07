package com.example.clubdb.servicelmpl;
import com.example.clubdb.model.Promociones;
import com.example.clubdb.repository.PromocionesRepository;
import com.example.clubdb.service.PromocionesService;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class PromocionesServicelmpl implements  PromocionesService {
    private final PromocionesRepository promocionesRepository;

    public PromocionesServicelmpl(PromocionesRepository promocionesRepository) {
        this.promocionesRepository = promocionesRepository;
    }

    @Override
    public Promociones create(Promociones p) { return promocionesRepository.save(p); }

    @Override
    public Promociones update(Promociones p) { return promocionesRepository.save(p); }

    @Override
    public Optional<Promociones> read(Long id) { return promocionesRepository.findById(id); }

    @Override
    public void delete(Long id) { promocionesRepository.deleteById(id); }

    @Override
    public Iterable<Promociones> readAll() { return promocionesRepository.findAll(); }
}
