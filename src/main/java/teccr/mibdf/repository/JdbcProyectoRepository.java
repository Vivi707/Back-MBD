package teccr.mibdf.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import teccr.mibdf.data.NuevoProyecto;
import teccr.mibdf.data.ProyectoResumen;
import java.util.List;

@Repository
public class JdbcProyectoRepository implements ProyectoRepository {
    private final JdbcTemplate jdbcTemplate;

    public JdbcProyectoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<ProyectoResumen> findAll() {
        String sql = "SELECT id_proyecto, proyecto, minutos_edicion FROM mibdf.fn_edicion_por_proyecto()";
        return jdbcTemplate.query(sql, (rs, rowNum) -> new ProyectoResumen(
                rs.getInt("id_proyecto"),
                rs.getString("proyecto"),
                rs.getLong("minutos_edicion")));
    }

    @Override
    public int insert(NuevoProyecto proyecto) {
        String sql = """
                INSERT INTO mibdf.proyecto (id_usuario, titulo, descripcion, fecha_inicio, fecha_fin)
                VALUES (mibdf.fn_usuario_actual(), ?, ?, ?, ?)
                """;
        return jdbcTemplate.update(sql, proyecto.titulo().trim(), proyecto.descripcion(),
                proyecto.fechaInicio(), proyecto.fechaFin());
    }
}
