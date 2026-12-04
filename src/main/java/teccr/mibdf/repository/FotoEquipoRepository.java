package teccr.mibdf.repository;
import teccr.mibdf.data.NuevoFotoEquipo;
import teccr.mibdf.data.AsociacionFotoEquipo;
import java.util.List;

public interface FotoEquipoRepository {
    List<AsociacionFotoEquipo> findAll();
    int insert(NuevoFotoEquipo datos);
}
