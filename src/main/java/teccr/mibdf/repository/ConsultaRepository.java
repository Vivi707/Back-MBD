package teccr.mibdf.repository;
import java.util.List;
import teccr.mibdf.data.*;
public interface ConsultaRepository {
    List<Referencia> catalogo();
    List<EdicionAnual> edicionAnual();
    Identidad identidad();
}
