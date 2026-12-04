package teccr.mibdf.repository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import teccr.mibdf.data.NuevoEquipo;

@Repository
public class JdbcEquipoRepository implements EquipoRepository {
    private final JdbcTemplate jdbcTemplate;

    public JdbcEquipoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public int insert(NuevoEquipo datos) {
        // El propietario se resuelve con la sesion real de PostgreSQL.
        String sql = """
                INSERT INTO mibdf.equipo (id_usuario, tipo, marca, modelo, numero_serie)
                VALUES (mibdf.fn_usuario_actual(), ?, ?, ?, ?)
                """;
        return jdbcTemplate.update(sql,
                datos.tipo().trim(),
                datos.marca().trim(),
                datos.modelo().trim(),
                datos.numeroSerie());
    }
}
