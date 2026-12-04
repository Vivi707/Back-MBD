package teccr.mibdf.repository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import teccr.mibdf.data.NuevaEdicion;

@Repository
public class JdbcEdicionRepository implements EdicionRepository {
    private final JdbcTemplate jdbcTemplate;

    public JdbcEdicionRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public int insert(NuevaEdicion datos) {
        // El propietario se resuelve con la sesion real de PostgreSQL.
        String sql = """
                INSERT INTO mibdf.edicion (id_usuario, id_usuario_foto, id_foto, inicio, minutos, software, notas)
                VALUES (mibdf.fn_usuario_actual(), ?, ?, ?, ?, ?, ?)
                """;
        return jdbcTemplate.update(sql,
                datos.idUsuarioFoto(),
                datos.idFoto(),
                datos.inicio(),
                datos.minutos(),
                datos.software().trim(),
                datos.notas());
    }
}
