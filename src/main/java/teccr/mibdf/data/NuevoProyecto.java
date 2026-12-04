package teccr.mibdf.data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

// El cliente no puede elegir el identificador del creador.
public record NuevoProyecto(
        @NotBlank @Size(max = 120) String titulo,
        String descripcion,
        @NotNull LocalDate fechaInicio,
        LocalDate fechaFin) {}
