package teccr.mibdf.api;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import teccr.mibdf.data.NuevaSesion;
import teccr.mibdf.service.SesionService;

@RestController
@RequestMapping("/api/v1/sesiones")
public class SesionController {
    private final SesionService service;

    public SesionController(SesionService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void crear(@Valid @RequestBody NuevaSesion datos) {
        service.crear(datos);
    }
}
