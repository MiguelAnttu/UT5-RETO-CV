package edu.altair.crm.services.impl;

import java.util.List;
import java.util.stream.Collectors;
import java.time.LocalDate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import edu.altair.crm.dtos.*;
import edu.altair.crm.entities.*;
import edu.altair.crm.exceptions.ResourceNotFoundException;
import edu.altair.crm.repositories.*;
import edu.altair.crm.services.ExperienciaService;

@Service
@Transactional

public class ExperienciaServiceImpl implements ExperienciaService {

	private final ExperienciaRepository experienciaRepository;
	private final CvRepository cvRepository;

	public ExperienciaServiceImpl(ExperienciaRepository experienciaRepository, CvRepository cvRepository) {
		super();
		this.experienciaRepository = experienciaRepository;
		this.cvRepository = cvRepository;
	}

	private ExperienciaResponseDto toDto(Experiencia e) {
		return new ExperienciaResponseDto(e.getId(), e.getEmpresa(), e.getPuesto(), e.getDescripcion(),
				e.getFechaInicio(), e.getFechaFin(), e.getCv().getId());
	}

	private void mapToEntity(ExperienciaRequestDto dto, Experiencia e) {
		if (dto.fechaFin() != null && dto.fechaFin().isBefore(dto.fechaInicio())) {
			throw new IllegalArgumentException("La fecha final no puede ser anterior a la inicial");
		}
		e.setEmpresa(dto.empresa());
		e.setPuesto(dto.puesto());
		e.setDescripcion(dto.descripcion());
		e.setFechaInicio(dto.fechaInicio());
		e.setFechaFin(dto.fechaFin());
	}

	private Experiencia buscar(Long id) {
		return experienciaRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Experiencia no encontrado con id: " + id));
	}

	@Override
	public List<ExperienciaResponseDto> obtenerTodos() {
		return experienciaRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
	}

	@Override
	public ExperienciaResponseDto obtenerPorId(Long id) {
		return toDto(buscar(id));
	}

	@Override
	public ExperienciaResponseDto crear(ExperienciaRequestDto requestDto) {
		Experiencia e = new Experiencia();
		Cv cv = cvRepository.findById(requestDto.idCv())
				.orElseThrow(() -> new ResourceNotFoundException("CV no encontrado"));
		e.setCv(cv);
		cv.setFechaActualizacion(LocalDate.now());
		mapToEntity(requestDto, e);
		return toDto(experienciaRepository.save(e));
	}

	@Override
	public ExperienciaResponseDto actualizarPorId(Long id, ExperienciaRequestDto requestDto) {
		Experiencia e = buscar(id);
		if (!e.getCv().getId().equals(requestDto.idCv()))
			throw new IllegalArgumentException("No se puede cambiar el CV asociado");
		e.getCv().setFechaActualizacion(LocalDate.now());
		mapToEntity(requestDto, e);
		return toDto(experienciaRepository.save(e));
	}

	@Override
	public void borrarPorId(Long id) {
		Experiencia e = buscar(id);
		e.getCv().setFechaActualizacion(LocalDate.now());
		experienciaRepository.delete(e);
	}

	@Override
	public List<ExperienciaResponseDto> obtenerPorCv(Long idCv) {
		if (!cvRepository.existsById(idCv))
			throw new ResourceNotFoundException("CV no encontrado");
		return experienciaRepository.findByCv_Id(idCv).stream().map(this::toDto).collect(Collectors.toList());
	}
}
