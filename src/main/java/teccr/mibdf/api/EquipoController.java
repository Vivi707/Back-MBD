package teccr.mibdf.api;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import teccr.mibdf.data.NuevoEquipo;
import teccr.mibdf.service.EquipoService;

@RestController
@RequestMapping("/api/v1/equipos")
public class EquipoController {
    private final EquipoService service;

    public EquipoController(EquipoService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void crear(@Valid @RequestBody NuevoEquipo datos) {
        service.crear(datos);
    }
}
