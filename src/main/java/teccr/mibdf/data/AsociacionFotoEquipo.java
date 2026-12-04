package teccr.mibdf.data;

// Representa una asociacion existente, con las dos claves compuestas.
public record AsociacionFotoEquipo(
        int idUsuario,
        int idFoto,
        String nombreArchivo,
        int idUsuarioEquipo,
        int idEquipo,
        String equipo) {}
