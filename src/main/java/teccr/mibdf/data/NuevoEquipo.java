package teccr.mibdf.data;
import jakarta.validation.constraints.*;
import java.time.OffsetDateTime;

// Solo contiene los datos que puede escoger el cliente; no el creador.
public record NuevoEquipo(
        @NotBlank @Pattern(regexp="camara|lente|tripode|flash|otro") String tipo,
        @NotBlank @Size(max=60) String marca,
        @NotBlank @Size(max=100) String modelo,
        @Size(max=100) String numeroSerie) {}
