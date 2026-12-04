package teccr.mibdf.config;

import java.sql.Connection;
import java.sql.SQLException;
import org.springframework.jdbc.datasource.AbstractDataSource;
import org.springframework.jdbc.datasource.SingleConnectionDataSource;
import org.springframework.stereotype.Component;

// Cada solicitud HTTP usa exclusivamente su propia conexion PostgreSQL.
@Component
public class ConexionPorSolicitud extends AbstractDataSource {
    private final ThreadLocal<SingleConnectionDataSource> actual = new ThreadLocal<>();

    public void vincular(Connection conexion) {
        // true: JdbcTemplate puede llamar close() sin cerrar la conexion real.
        actual.set(new SingleConnectionDataSource(conexion, true));
    }

    public void desvincular() {
        actual.remove();
    }

    @Override
    public Connection getConnection() throws SQLException {
        SingleConnectionDataSource origen = actual.get();
        if (origen == null) {
            throw new SQLException("No hay una conexion autenticada para esta solicitud");
        }
        return origen.getConnection();
    }

    @Override
    public Connection getConnection(String usuario, String clave) throws SQLException {
        throw new SQLException("La autenticacion se realiza en el filtro HTTP");
    }
}
