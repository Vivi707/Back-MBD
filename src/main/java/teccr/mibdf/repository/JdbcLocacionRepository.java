package teccr.mibdf.repository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import teccr.mibdf.data.NuevaLocacion;

@Repository
public class JdbcLocacionRepository implements LocacionRepository {
    private final JdbcTemplate jdbcTemplate;

    public JdbcLocacionRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public int insert(NuevaLocacion datos) {
        // El propietario se resuelve con la sesion real de PostgreSQL.
        String sql = """
                INSERT INTO mibdf.locacion (id_usuario, nombre, pais, provincia, descripcion)
                VALUES (mibdf.fn_usuario_actual(), ?, ?, ?, ?)
                """;
        return jdbcTemplate.update(sql,
                datos.nombre().trim(),
                datos.pais().trim(),
                datos.provincia(),
                datos.descripcion());
    }
}
