package teccr.mibdf.repository;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import teccr.mibdf.data.*;

@Repository
public class JdbcConsultaRepository implements ConsultaRepository {
    private final JdbcTemplate jdbcTemplate;
    public JdbcConsultaRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    @Override
    public List<Referencia> catalogo() {
        String sql = "SELECT tipo, id_usuario, id, etiqueta, colaboracion FROM mibdf.vw_catalogo_rest ORDER BY tipo,id_usuario,id";
        return jdbcTemplate.query(sql, (rs,n) -> new Referencia(
            rs.getString("tipo"),rs.getInt("id_usuario"),rs.getInt("id"),rs.getString("etiqueta"),rs.getBoolean("colaboracion")));
    }
    @Override
    public List<EdicionAnual> edicionAnual() {
        return jdbcTemplate.query("SELECT anio,minutos_edicion FROM mibdf.fn_edicion_por_anio()",
            (rs,n) -> new EdicionAnual(rs.getInt("anio"),rs.getLong("minutos_edicion")));
    }
    @Override
    public Identidad identidad() {
        return jdbcTemplate.queryForObject("SELECT mibdf.fn_usuario_actual() AS id_usuario, SESSION_USER AS login",
            (rs,n) -> new Identidad(rs.getInt("id_usuario"),rs.getString("login")));
    }
}
