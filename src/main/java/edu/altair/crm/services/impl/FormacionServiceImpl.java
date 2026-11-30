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
import edu.altair.crm.services.FormacionService;


@Service
@Transactional
public class FormacionServiceImpl implements FormacionService {

	private final FormacionRepository formacionRepository;
	private final CvRepository cvRepository;

	public FormacionServiceImpl(FormacionRepository formacionRepository, CvRepository cvRepository) {
		super();
		this.formacionRepository = formacionRepository;
		this.cvRepository = cvRepository;
	}

	private FormacionResponseDto toDto(Formacion e) {
		return new FormacionResponseDto(e.getId(), e.getCentro(), e.getTitulacion(), e.getFechaInicio(),
				e.getFechaFin(), e.getCv().getId());
	}

	private void mapToEntity(FormacionRequestDto dto, Formacion e) {
		if (dto.fechaFin() != null && dto.fechaFin().isBefore(dto.fechaInicio())) {
			throw new IllegalArgumentException("La fecha final no puede ser anterior a la inicial");
		}
		e.setCentro(dto.centro());
		e.setTitulacion(dto.titulacion());
		e.setFechaInicio(dto.fechaInicio());
		e.setFechaFin(dto.fechaFin());
	}

	private Formacion buscar(Long id) {
		return formacionRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Formacion no encontrado con id: " + id));
	}

	@Override
	public List<FormacionResponseDto> obtenerTodos() {
		return formacionRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
	}

	@Override
	public FormacionResponseDto obtenerPorId(Long id) {
		return toDto(buscar(id));
	}

	@Override
	public FormacionResponseDto crear(FormacionRequestDto requestDto) {
		Formacion e = new Formacion();
		Cv cv = cvRepository.findById(requestDto.idCv())
				.orElseThrow(() -> new ResourceNotFoundException("CV no encontrado"));
		e.setCv(cv);
		cv.setFechaActualizacion(LocalDate.now());
		mapToEntity(requestDto, e);
		return toDto(formacionRepository.save(e));
	}

	@Override
	public FormacionResponseDto actualizarPorId(Long id, FormacionRequestDto requestDto) {
		Formacion e = buscar(id);
		if (!e.getCv().getId().equals(requestDto.idCv()))
			throw new IllegalArgumentException("No se puede cambiar el CV asociado");
		e.getCv().setFechaActualizacion(LocalDate.now());
		mapToEntity(requestDto, e);
		return toDto(formacionRepository.save(e));
	}

	@Override
	public void borrarPorId(Long id) {
		Formacion e = buscar(id);
		e.getCv().setFechaActualizacion(LocalDate.now());
		formacionRepository.delete(e);
	}

	@Override
	public List<FormacionResponseDto> obtenerPorCv(Long idCv) {
		if (!cvRepository.existsById(idCv))
			throw new ResourceNotFoundException("CV no encontrado");
		return formacionRepository.findByCv_Id(idCv).stream().map(this::toDto).collect(Collectors.toList());
	}
}
