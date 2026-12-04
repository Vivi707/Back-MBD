package teccr.mibdf.service;
import org.springframework.stereotype.Service;
import teccr.mibdf.data.NuevoFotoEquipo;
import teccr.mibdf.data.AsociacionFotoEquipo;
import java.util.List;
import teccr.mibdf.repository.FotoEquipoRepository;

@Service
public class FotoEquipoService {
    private final FotoEquipoRepository repository;

    public FotoEquipoService(FotoEquipoRepository repository) {
        this.repository = repository;
    }

    public List<AsociacionFotoEquipo> listar() {
        return repository.findAll();
    }

    public void crear(NuevoFotoEquipo datos) {
        if (repository.insert(datos) != 1) {
            throw new IllegalStateException("No se inserto el registro");
        }
    }
}
