package teccr.mibdf.repository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import teccr.mibdf.data.NuevaSesion;

@Repository
public class JdbcSesionRepository implements SesionRepository {
    private final JdbcTemplate jdbcTemplate;

    public JdbcSesionRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public int insert(NuevaSesion datos) {
        // El propietario se resuelve con la sesion real de PostgreSQL.
        String sql = """
                INSERT INTO mibdf.sesion (id_usuario, id_usuario_proyecto, id_proyecto, id_usuario_locacion, id_locacion, titulo, tipo, inicio, notas)
                VALUES (mibdf.fn_usuario_actual(), ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        return jdbcTemplate.update(sql,
                datos.idUsuarioProyecto(),
                datos.idProyecto(),
                datos.idUsuarioLocacion(),
                datos.idLocacion(),
                datos.titulo().trim(),
                datos.tipo().trim(),
                datos.inicio(),
                datos.notas());
    }
}
