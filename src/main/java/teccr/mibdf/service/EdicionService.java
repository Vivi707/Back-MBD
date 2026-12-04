package teccr.mibdf.service;
import org.springframework.stereotype.Service;
import teccr.mibdf.data.NuevaEdicion;
import teccr.mibdf.repository.EdicionRepository;

@Service
public class EdicionService {
    private final EdicionRepository repository;

    public EdicionService(EdicionRepository repository) {
        this.repository = repository;
    }

    public void crear(NuevaEdicion datos) {
        if (repository.insert(datos) != 1) {
            throw new IllegalStateException("No se inserto el registro");
        }
    }
}
