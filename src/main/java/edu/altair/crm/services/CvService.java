package edu.altair.crm.services;

import java.util.List;
import edu.altair.crm.dtos.*;

public interface CvService {
	List<CvResponseDto> obtenerTodos();

	CvResponseDto obtenerPorId(Long id);

	CvResponseDto crear(CvRequestDto requestDto);

	CvResponseDto actualizarPorId(Long id, CvRequestDto requestDto);

	void borrarPorId(Long id);

	CvResponseDto obtenerPorAlumno(Long idAlumno);

	CvResponseDto asociarAptitud(Long id, Long idAptitud);

	CvResponseDto quitarAptitud(Long id, Long idAptitud);
}
