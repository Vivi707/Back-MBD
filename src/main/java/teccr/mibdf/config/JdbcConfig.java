package teccr.mibdf.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration
public class JdbcConfig {
    @Bean
    public JdbcTemplate jdbcTemplate(ConexionPorSolicitud conexiones) {
        return new JdbcTemplate(conexiones);
    }
}
