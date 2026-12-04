package teccr.mibdf.service;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import teccr.mibdf.data.NuevoProyecto;
import teccr.mibdf.data.ProyectoResumen;
import teccr.mibdf.repository.ProyectoRepository;
import java.util.List;

@Service
public class ProyectoService {
    private final ProyectoRepository repository;

    public ProyectoService(ProyectoRepository repository) {
        this.repository = repository;
    }

    public List<ProyectoResumen> getProyectos() {
        return repository.findAll();
    }

    public void crear(NuevoProyecto proyecto) {
        if (proyecto.fechaFin() != null && proyecto.fechaFin().isBefore(proyecto.fechaInicio())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Fecha fin anterior a fecha inicio");
        }
        if (repository.insert(proyecto) != 1) {
            throw new IllegalStateException("No se inserto el proyecto");
        }
    }
}
