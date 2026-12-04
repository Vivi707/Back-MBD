package teccr.mibdf.api;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import teccr.mibdf.data.NuevoFotoEquipo;
import teccr.mibdf.data.AsociacionFotoEquipo;
import java.util.List;
import teccr.mibdf.service.FotoEquipoService;

@RestController
@RequestMapping("/api/v1/foto-equipo")
public class FotoEquipoController {
    private final FotoEquipoService service;

    public FotoEquipoController(FotoEquipoService service) {
        this.service = service;
    }

    @GetMapping
    public List<AsociacionFotoEquipo> listar() {
        return service.listar();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void crear(@Valid @RequestBody NuevoFotoEquipo datos) {
        service.crear(datos);
    }
}
