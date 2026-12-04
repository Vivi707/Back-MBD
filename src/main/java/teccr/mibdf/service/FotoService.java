package teccr.mibdf.service;
import org.springframework.stereotype.Service;
import teccr.mibdf.data.NuevaFoto;
import teccr.mibdf.repository.FotoRepository;

@Service
public class FotoService {
    private final FotoRepository repository;

    public FotoService(FotoRepository repository) {
        this.repository = repository;
    }

    public void crear(NuevaFoto datos) {
        if (repository.insert(datos) != 1) {
            throw new IllegalStateException("No se inserto el registro");
        }
    }
}
