package edu.altair.crm.dtos;

import jakarta.validation.constraints.*;

public record CvRequestDto(@NotNull Long idAlumno, @Size(max = 500) String descripcion) {
}
