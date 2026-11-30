package edu.altair.crm.services.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import edu.altair.crm.dtos.*;
import edu.altair.crm.entities.*;
import edu.altair.crm.exceptions.ResourceNotFoundException;
import edu.altair.crm.repositories.*;
import edu.altair.crm.services.AptitudService;

@Service
@Transactional

public class AptitudServiceImpl implements AptitudService {

	private final AptitudRepository aptitudRepository;
	private final CvRepository cvRepository;

	public AptitudServiceImpl(AptitudRepository aptitudRepository, CvRepository cvRepository) {
		super();
		this.aptitudRepository = aptitudRepository;
		this.cvRepository = cvRepository;
	}

	private AptitudResponseDto toDto(Aptitud e) {
		return new AptitudResponseDto(e.getId(), e.getNombre(), e.getDescripcion()

		);
	}

	private void mapToEntity(AptitudRequestDto dto, Aptitud e) {
		e.setNombre(dto.nombre());
		e.setDescripcion(dto.descripcion());
	}

	private Aptitud buscar(Long id) {
		return aptitudRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Aptitud no encontrado con id: " + id));
	}

	@Override
	public List<AptitudResponseDto> obtenerTodos() {
		return aptitudRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
	}

	@Override
	public AptitudResponseDto obtenerPorId(Long id) {
		return toDto(buscar(id));
	}

	@Override
	public AptitudResponseDto crear(AptitudRequestDto requestDto) {
		Aptitud e = new Aptitud();
		mapToEntity(requestDto, e);
		return toDto(aptitudRepository.save(e));
	}

	@Override
	public AptitudResponseDto actualizarPorId(Long id, AptitudRequestDto requestDto) {
		Aptitud e = buscar(id);
		mapToEntity(requestDto, e);
		return toDto(aptitudRepository.save(e));
	}

	@Override
	public void borrarPorId(Long id) {
		Aptitud e = buscar(id);
		if (cvRepository.existsByAptitudes_Id(id))
			throw new ResponseStatusException(HttpStatus.CONFLICT, "La aptitud está asociada a un CV");
		aptitudRepository.delete(e);
	}

}
