package teccr.mibdf.repository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import teccr.mibdf.data.NuevoFotoEquipo;
import teccr.mibdf.data.AsociacionFotoEquipo;
import java.util.List;

@Repository
public class JdbcFotoEquipoRepository implements FotoEquipoRepository {
    private final JdbcTemplate jdbcTemplate;

    public JdbcFotoEquipoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<AsociacionFotoEquipo> findAll() {
        String sql = """
                SELECT id_usuario, id_foto, nombre_archivo,
                       id_usuario_equipo, id_equipo, equipo
                FROM mibdf.vw_foto_equipo_rest
                ORDER BY id_foto, id_usuario_equipo, id_equipo
                """;
        return jdbcTemplate.query(sql, (rs, rowNum) -> new AsociacionFotoEquipo(
                rs.getInt("id_usuario"),
                rs.getInt("id_foto"),
                rs.getString("nombre_archivo"),
                rs.getInt("id_usuario_equipo"),
                rs.getInt("id_equipo"),
                rs.getString("equipo")));
    }

    @Override
    public int insert(NuevoFotoEquipo datos) {
        // El propietario se resuelve con la sesion real de PostgreSQL.
        String sql = """
                INSERT INTO mibdf.foto_equipo (id_usuario, id_foto, id_usuario_equipo, id_equipo)
                VALUES (mibdf.fn_usuario_actual(), ?, ?, ?)
                """;
        return jdbcTemplate.update(sql,
                datos.idFoto(),
                datos.idUsuarioEquipo(),
                datos.idEquipo());
    }
}
