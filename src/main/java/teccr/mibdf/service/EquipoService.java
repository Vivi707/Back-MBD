package teccr.mibdf.service;
import org.springframework.stereotype.Service;
import teccr.mibdf.data.NuevoEquipo;
import teccr.mibdf.repository.EquipoRepository;

@Service
public class EquipoService {
    private final EquipoRepository repository;

    public EquipoService(EquipoRepository repository) {
        this.repository = repository;
    }

    public void crear(NuevoEquipo datos) {
        if (repository.insert(datos) != 1) {
            throw new IllegalStateException("No se inserto el registro");
        }
    }
}
