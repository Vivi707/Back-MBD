package teccr.mibdf.data;
import jakarta.validation.constraints.*;
import java.time.OffsetDateTime;

// Solo contiene los datos que puede escoger el cliente; no el creador.
public record NuevaLocacion(
        @NotBlank @Size(max=120) String nombre,
        @NotBlank @Size(max=80) String pais,
        @Size(max=80) String provincia,
        String descripcion) {}
