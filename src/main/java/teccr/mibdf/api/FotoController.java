package teccr.mibdf.api;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import teccr.mibdf.data.NuevaFoto;
import teccr.mibdf.service.FotoService;

@RestController
@RequestMapping("/api/v1/fotos")
public class FotoController {
    private final FotoService service;

    public FotoController(FotoService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void crear(@Valid @RequestBody NuevaFoto datos) {
        service.crear(datos);
    }
}
