package teccr.mibdf.service;
import org.springframework.stereotype.Service;
import teccr.mibdf.data.NuevaLocacion;
import teccr.mibdf.repository.LocacionRepository;

@Service
public class LocacionService {
    private final LocacionRepository repository;

    public LocacionService(LocacionRepository repository) {
        this.repository = repository;
    }

    public void crear(NuevaLocacion datos) {
        if (repository.insert(datos) != 1) {
            throw new IllegalStateException("No se inserto el registro");
        }
    }
}
