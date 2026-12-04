package teccr.mibdf.service;
import org.springframework.stereotype.Service;
import teccr.mibdf.data.NuevaSesion;
import teccr.mibdf.repository.SesionRepository;

@Service
public class SesionService {
    private final SesionRepository repository;

    public SesionService(SesionRepository repository) {
        this.repository = repository;
    }

    public void crear(NuevaSesion datos) {
        if (repository.insert(datos) != 1) {
            throw new IllegalStateException("No se inserto el registro");
        }
    }
}
