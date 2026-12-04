package teccr.mibdf.service;
import java.util.List;
import org.springframework.stereotype.Service;
import teccr.mibdf.data.*;
import teccr.mibdf.repository.ConsultaRepository;
@Service
public class ConsultaService {
    private final ConsultaRepository repository;
    public ConsultaService(ConsultaRepository repository) { this.repository = repository; }
    public List<Referencia> catalogo() { return repository.catalogo(); }
    public List<EdicionAnual> edicionAnual() { return repository.edicionAnual(); }
    public Identidad identidad() { return repository.identidad(); }
}
