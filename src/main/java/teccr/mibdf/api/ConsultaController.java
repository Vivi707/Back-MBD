package teccr.mibdf.api;
import java.util.List;
import org.springframework.web.bind.annotation.*;
import teccr.mibdf.data.*;
import teccr.mibdf.service.ConsultaService;
@RestController
@RequestMapping("/api/v1")
public class ConsultaController {
    private final ConsultaService service;
    public ConsultaController(ConsultaService service) { this.service = service; }
    @GetMapping("/catalogo")
    public List<Referencia> catalogo() { return service.catalogo(); }
    @GetMapping("/reportes/edicion-anual")
    public List<EdicionAnual> edicionAnual() { return service.edicionAnual(); }
    @GetMapping("/identidad")
    public Identidad identidad() { return service.identidad(); }
}
