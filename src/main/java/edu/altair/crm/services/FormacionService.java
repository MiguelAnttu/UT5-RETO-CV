package edu.altair.crm.services;

import java.util.List;
import edu.altair.crm.dtos.*;

public interface FormacionService {
	List<FormacionResponseDto> obtenerTodos();

	FormacionResponseDto obtenerPorId(Long id);

	FormacionResponseDto crear(FormacionRequestDto requestDto);

	FormacionResponseDto actualizarPorId(Long id, FormacionRequestDto requestDto);

	void borrarPorId(Long id);

	List<FormacionResponseDto> obtenerPorCv(Long idCv);
}
