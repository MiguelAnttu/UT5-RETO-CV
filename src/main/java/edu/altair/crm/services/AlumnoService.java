package edu.altair.crm.services;

import java.util.List;
import edu.altair.crm.dtos.*;

public interface AlumnoService {
	List<AlumnoResponseDto> obtenerTodos();

	AlumnoResponseDto obtenerPorId(Long id);

	AlumnoResponseDto crear(AlumnoRequestDto requestDto);

	AlumnoResponseDto actualizarPorId(Long id, AlumnoRequestDto requestDto);

	void borrarPorId(Long id);
}
