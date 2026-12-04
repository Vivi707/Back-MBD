package teccr.mibdf.data;
import jakarta.validation.constraints.*;
import java.time.OffsetDateTime;

// Solo contiene los datos que puede escoger el cliente; no el creador.
public record NuevaSesion(
        @NotNull @Positive Integer idUsuarioProyecto,
        @NotNull @Positive Integer idProyecto,
        @NotNull @Positive Integer idUsuarioLocacion,
        @NotNull @Positive Integer idLocacion,
        @NotBlank @Size(max=120) String titulo,
        @NotBlank @Pattern(regexp="retrato|paisaje|nocturna|macro|urbana|evento|otra") String tipo,
        @NotNull OffsetDateTime inicio,
        String notas) {}
