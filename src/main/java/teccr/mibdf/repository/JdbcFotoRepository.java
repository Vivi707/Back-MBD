package teccr.mibdf.repository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import teccr.mibdf.data.NuevaFoto;

@Repository
public class JdbcFotoRepository implements FotoRepository {
    private final JdbcTemplate jdbcTemplate;

    public JdbcFotoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public int insert(NuevaFoto datos) {
        // El propietario se resuelve con la sesion real de PostgreSQL.
        String sql = """
                INSERT INTO mibdf.foto (id_usuario, id_usuario_sesion, id_sesion, id_usuario_identificado, nombre_archivo, fecha_toma, calificacion, notas)
                VALUES (mibdf.fn_usuario_actual(), ?, ?, ?, ?, ?, ?, ?)
                """;
        return jdbcTemplate.update(sql,
                datos.idUsuarioSesion(),
                datos.idSesion(),
                datos.idUsuarioIdentificado(),
                datos.nombreArchivo().trim(),
                datos.fechaToma(),
                datos.calificacion(),
                datos.notas());
    }
}
