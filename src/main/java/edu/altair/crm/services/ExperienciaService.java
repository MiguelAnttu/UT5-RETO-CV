package edu.altair.crm.services;

import java.util.List;
import edu.altair.crm.dtos.*;

public interface ExperienciaService {
	List<ExperienciaResponseDto> obtenerTodos();

	ExperienciaResponseDto obtenerPorId(Long id);

	ExperienciaResponseDto crear(ExperienciaRequestDto requestDto);

	ExperienciaResponseDto actualizarPorId(Long id, ExperienciaRequestDto requestDto);

	void borrarPorId(Long id);

	List<ExperienciaResponseDto> obtenerPorCv(Long idCv);
}
