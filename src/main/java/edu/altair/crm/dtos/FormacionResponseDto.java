package edu.altair.crm.dtos;

import java.time.LocalDate;

public record FormacionResponseDto(Long id, String centro, String titulacion, LocalDate fechaInicio, LocalDate fechaFin,
		Long idCv) {
}
