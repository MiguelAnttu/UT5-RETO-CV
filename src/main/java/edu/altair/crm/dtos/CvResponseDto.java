package edu.altair.crm.dtos;

import java.time.LocalDate;
import java.util.List;

public record CvResponseDto(Long id, String descripcion, Long idAlumno, LocalDate fechaCreacion,
		LocalDate fechaActualizacion, List<ExperienciaResponseDto> experiencias, List<FormacionResponseDto> formaciones,
		List<AptitudResponseDto> aptitudes) {
}
