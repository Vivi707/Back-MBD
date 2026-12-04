package teccr.mibdf.api;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import teccr.mibdf.data.NuevoProyecto;
import teccr.mibdf.data.ProyectoResumen;
import teccr.mibdf.service.ProyectoService;
import java.util.List;

@RestController
@RequestMapping("/api/v1/proyectos")
public class ProyectosController {
    private final ProyectoService service;

    public ProyectosController(ProyectoService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProyectoResumen> listar() {
        return service.getProyectos();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void crear(@Valid @RequestBody NuevoProyecto proyecto) {
        service.crear(proyecto);
    }
}
