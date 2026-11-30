package edu.altair.crm.dtos;

import java.time.LocalDate;

import jakarta.validation.constraints.*;

public record FormacionRequestDto(@NotNull Long idCv, @NotBlank @Size(max = 150) String centro,
		@NotBlank @Size(max = 150) String titulacion, @NotNull LocalDate fechaInicio, LocalDate fechaFin) {
}
