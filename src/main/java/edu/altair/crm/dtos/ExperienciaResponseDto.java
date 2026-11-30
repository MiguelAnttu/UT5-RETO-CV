package edu.altair.crm.dtos;

import java.time.LocalDate;

public record ExperienciaResponseDto(
    Long id,
    String empresa,
    String puesto,
    String descripcion,
    LocalDate fechaInicio,
    LocalDate fechaFin,
    Long idCv
) {}
