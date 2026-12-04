package teccr.mibdf.api;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import teccr.mibdf.data.NuevaEdicion;
import teccr.mibdf.service.EdicionService;

@RestController
@RequestMapping("/api/v1/ediciones")
public class EdicionController {
    private final EdicionService service;

    public EdicionController(EdicionService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void crear(@Valid @RequestBody NuevaEdicion datos) {
        service.crear(datos);
    }
}
