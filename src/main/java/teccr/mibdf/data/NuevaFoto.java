package teccr.mibdf.data;
import jakarta.validation.constraints.*;
import java.time.OffsetDateTime;

// Solo contiene los datos que puede escoger el cliente; no el creador.
public record NuevaFoto(
        @NotNull @Positive Integer idUsuarioSesion,
        @NotNull @Positive Integer idSesion,
        @Positive Integer idUsuarioIdentificado,
        @NotBlank @Size(max=255) String nombreArchivo,
        @NotNull OffsetDateTime fechaToma,
        @Min(1) @Max(5) Integer calificacion,
        String notas) {}
