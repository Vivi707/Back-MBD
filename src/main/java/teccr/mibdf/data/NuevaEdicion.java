package teccr.mibdf.data;
import jakarta.validation.constraints.*;
import java.time.OffsetDateTime;

// Solo contiene los datos que puede escoger el cliente; no el creador.
public record NuevaEdicion(
        @NotNull @Positive Integer idUsuarioFoto,
        @NotNull @Positive Integer idFoto,
        @NotNull OffsetDateTime inicio,
        @NotNull @Min(1) @Max(1440) Integer minutos,
        @NotBlank @Size(max=80) String software,
        String notas) {}
