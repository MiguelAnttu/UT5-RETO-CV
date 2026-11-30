package edu.altair.crm.dtos;

import java.time.LocalDate;
import jakarta.validation.constraints.*;

public record ExperienciaRequestDto(@NotNull Long idCv, @NotBlank @Size(max = 150) String empresa,
		@NotBlank @Size(max = 100) String puesto, @Size(max = 500) String descripcion, @NotNull LocalDate fechaInicio,
		LocalDate fechaFin) {
}
