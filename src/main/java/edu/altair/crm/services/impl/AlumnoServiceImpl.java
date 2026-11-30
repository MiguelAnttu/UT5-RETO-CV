package edu.altair.crm.services.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import edu.altair.crm.dtos.AlumnoRequestDto;
import edu.altair.crm.dtos.AlumnoResponseDto;
import edu.altair.crm.entities.Alumno;
import edu.altair.crm.exceptions.ResourceNotFoundException;
import edu.altair.crm.repositories.AlumnoRepository;
import edu.altair.crm.repositories.CvRepository;
import edu.altair.crm.services.AlumnoService;

@Service
@Transactional
public class AlumnoServiceImpl implements AlumnoService {

	private final AlumnoRepository alumnoRepository;
	private final CvRepository cvRepository;

	public AlumnoServiceImpl(AlumnoRepository alumnoRepository, CvRepository cvRepository) {
		super();
		this.alumnoRepository = alumnoRepository;
		this.cvRepository = cvRepository;
	}

	private AlumnoResponseDto toDto(Alumno e) {
		return new AlumnoResponseDto(e.getId(), e.getDni(), e.getNombre(), e.getApellidos(), e.getEmail(),
				e.getTelefono());
	}

	private void mapToEntity(AlumnoRequestDto dto, Alumno e) {
		e.setDni(dto.dni());
		e.setNombre(dto.nombre());
		e.setApellidos(dto.apellidos());
		e.setEmail(dto.email());
		e.setTelefono(dto.telefono());
	}

	private Alumno buscar(Long id) {
		return alumnoRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Alumno no encontrado con id: " + id));
	}

	@Override
	public List<AlumnoResponseDto> obtenerTodos() {
		return alumnoRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
	}

	@Override
	public AlumnoResponseDto obtenerPorId(Long id) {
		return toDto(buscar(id));
	}

	@Override
	public AlumnoResponseDto crear(AlumnoRequestDto requestDto) {
		Alumno e = new Alumno();
		mapToEntity(requestDto, e);
		return toDto(alumnoRepository.save(e));
	}

	@Override
	public AlumnoResponseDto actualizarPorId(Long id, AlumnoRequestDto requestDto) {
		Alumno e = buscar(id);
		mapToEntity(requestDto, e);
		return toDto(alumnoRepository.save(e));
	}

	@Override
	public void borrarPorId(Long id) {
		Alumno e = buscar(id);
		if (cvRepository.existsByAlumno_Id(id))
			throw new ResponseStatusException(HttpStatus.CONFLICT, "El alumno tiene un CV");
		alumnoRepository.delete(e);
	}

}
