package teccr.mibdf.api;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import teccr.mibdf.data.NuevaLocacion;
import teccr.mibdf.service.LocacionService;

@RestController
@RequestMapping("/api/v1/locaciones")
public class LocacionController {
    private final LocacionService service;

    public LocacionController(LocacionService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void crear(@Valid @RequestBody NuevaLocacion datos) {
        service.crear(datos);
    }
}
