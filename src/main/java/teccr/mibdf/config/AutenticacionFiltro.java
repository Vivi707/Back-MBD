package teccr.mibdf.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Base64;
import java.util.Set;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE + 10)
public class AutenticacionFiltro extends OncePerRequestFilter {
    private static final Set<String> USUARIOS = Set.of("stephanie", "fotografo_demo");
    private final ConexionPorSolicitud conexiones;
    private final String url;

    public AutenticacionFiltro(ConexionPorSolicitud conexiones,
            @Value("${mibdf.db.url}") String url) {
        this.conexiones = conexiones;
        this.url = url;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        return !request.getServletPath().startsWith("/api/")
                || "OPTIONS".equals(request.getMethod());
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
            HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        response.setHeader("Cache-Control", "no-store");
        String cabecera = request.getHeader("Authorization");
        if (cabecera == null || !cabecera.regionMatches(true, 0, "Basic ", 0, 6)) {
            noAutorizado(response);
            return;
        }
        String usuario;
        String clave;
        try {
            String texto = new String(Base64.getDecoder().decode(cabecera.substring(6)),
                    StandardCharsets.UTF_8);
            int separador = texto.indexOf(':');
            if (separador < 1) { noAutorizado(response); return; }
            usuario = texto.substring(0, separador);
            clave = texto.substring(separador + 1);
        } catch (IllegalArgumentException e) {
            noAutorizado(response);
            return;
        }
        // No permitir conexiones de administrador ni de roles tecnicos.
        if (!USUARIOS.contains(usuario) || clave.isEmpty()) {
            noAutorizado(response);
            return;
        }

        Connection conexion;
        try {
            // PostgreSQL comprueba la contrasena; no hay claves en Java.
            conexion = DriverManager.getConnection(url, usuario, clave);
        } catch (SQLException e) {
            if ("28P01".equals(e.getSQLState()) || "28000".equals(e.getSQLState())) {
                noAutorizado(response);
            } else {
                error(response, 503, "Base de datos no disponible");
            }
            return;
        }
        try (conexion) {
            // Comprobar que el login pertenece a un usuario logico del sistema.
            try (var sentencia = conexion.prepareStatement("SELECT mibdf.fn_usuario_actual()" );
                 var filas = sentencia.executeQuery()) {
                if (!filas.next() || filas.getObject(1) == null) {
                    noAutorizado(response);
                    return;
                }
            } catch (SQLException e) {
                error(response, 503, "No se pudo verificar la identidad en PostgreSQL");
                return;
            }
            conexiones.vincular(conexion);
            try {
                // Continuar a Controller, Service y Repository existentes.
                chain.doFilter(request, response);
            } finally {
                // Tomcat reutiliza hilos: nunca dejar la identidad anterior.
                conexiones.desvincular();
            }
        } catch (SQLException e) {
            if (!response.isCommitted()) {
                error(response, 503, "Error de conexion con PostgreSQL");
            }
        }
    }

    private void noAutorizado(HttpServletResponse response) throws IOException {
        response.setHeader("WWW-Authenticate", "Basic realm=\"MiBDF\", charset=\"UTF-8\"");
        error(response, 401, "Credenciales requeridas o incorrectas");
    }

    private void error(HttpServletResponse response, int codigo, String mensaje) throws IOException {
        response.setStatus(codigo);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write("{\"error\":\"" + mensaje + "\"}");
    }
}
