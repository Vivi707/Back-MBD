package teccr.mibdf.data;
import jakarta.validation.constraints.*;
import java.time.OffsetDateTime;

// Solo contiene los datos que puede escoger el cliente; no el creador.
public record NuevoFotoEquipo(
        @NotNull @Positive Integer idFoto,
        @NotNull @Positive Integer idUsuarioEquipo,
        @NotNull @Positive Integer idEquipo) {}
