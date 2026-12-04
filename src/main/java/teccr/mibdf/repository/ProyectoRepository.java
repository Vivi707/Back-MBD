package teccr.mibdf.repository;

import teccr.mibdf.data.NuevoProyecto;
import teccr.mibdf.data.ProyectoResumen;
import java.util.List;

public interface ProyectoRepository {
    List<ProyectoResumen> findAll();
    int insert(NuevoProyecto proyecto);
}
