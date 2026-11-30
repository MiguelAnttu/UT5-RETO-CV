package edu.altair.crm.services;

import java.util.List;
import edu.altair.crm.dtos.*;

public interface AptitudService {
	List<AptitudResponseDto> obtenerTodos();

	AptitudResponseDto obtenerPorId(Long id);

	AptitudResponseDto crear(AptitudRequestDto requestDto);

	AptitudResponseDto actualizarPorId(Long id, AptitudRequestDto requestDto);

	void borrarPorId(Long id);
}
