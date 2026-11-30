package edu.altair.crm.services.impl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import edu.altair.crm.dtos.AptitudResponseDto;
import edu.altair.crm.dtos.CvRequestDto;
import edu.altair.crm.dtos.CvResponseDto;
import edu.altair.crm.dtos.ExperienciaResponseDto;
import edu.altair.crm.dtos.FormacionResponseDto;
import edu.altair.crm.entities.Alumno;
import edu.altair.crm.entities.Aptitud;
import edu.altair.crm.entities.Cv;
import edu.altair.crm.entities.Experiencia;
import edu.altair.crm.entities.Formacion;
import edu.altair.crm.exceptions.ResourceNotFoundException;
import edu.altair.crm.repositories.AlumnoRepository;
import edu.altair.crm.repositories.AptitudRepository;
import edu.altair.crm.repositories.CvRepository;
import edu.altair.crm.services.CvService;

@Service
@Transactional
public class CvServiceImpl implements CvService {

	private final CvRepository cvRepository;
	private final AlumnoRepository alumnoRepository;
	private final AptitudRepository aptitudRepository;

	public CvServiceImpl(CvRepository cvRepository, AlumnoRepository alumnoRepository,
			AptitudRepository aptitudRepository) {
		super();
		this.cvRepository = cvRepository;
		this.alumnoRepository = alumnoRepository;
		this.aptitudRepository = aptitudRepository;
	}

	private List<ExperienciaResponseDto> obtenerExperiencias(Cv e) {

		List<ExperienciaResponseDto> experiencias = new ArrayList<>();

		for (Experiencia x : e.getExperiencias()) {

			ExperienciaResponseDto dto = new ExperienciaResponseDto(x.getId(), x.getEmpresa(), x.getPuesto(),
					x.getDescripcion(), x.getFechaInicio(), x.getFechaFin(), e.getId());

			experiencias.add(dto);
		}

		return experiencias;
	}

	private List<FormacionResponseDto> obtenerFormaciones(Cv e) {

		List<FormacionResponseDto> formaciones = new ArrayList<>();

		for (Formacion x : e.getFormaciones()) {

			FormacionResponseDto dto = new FormacionResponseDto(x.getId(), x.getCentro(), x.getTitulacion(),
					x.getFechaInicio(), x.getFechaFin(), e.getId());

			formaciones.add(dto);
		}

		return formaciones;
	}

	private List<AptitudResponseDto> obtenerAptitudes(Cv e) {

		List<AptitudResponseDto> aptitudes = new ArrayList<>();

		for (Aptitud x : e.getAptitudes()) {

			AptitudResponseDto dto = new AptitudResponseDto(x.getId(), x.getNombre(), x.getDescripcion());

			aptitudes.add(dto);
		}

		return aptitudes;
	}

	private CvResponseDto toDto(Cv e) {
		return new CvResponseDto(e.getId(), e.getDescripcion(), e.getAlumno().getId(), e.getFechaCreacion(),
				e.getFechaActualizacion(), obtenerExperiencias(e), obtenerFormaciones(e), obtenerAptitudes(e));
	}

	private void mapToEntity(CvRequestDto dto, Cv e) {
		e.setDescripcion(dto.descripcion());
	}

	private Cv buscar(Long id) {
		return cvRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Cv no encontrado con id: " + id));
	}

	@Override
	public List<CvResponseDto> obtenerTodos() {
		return cvRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
	}

	@Override
	public CvResponseDto obtenerPorId(Long id) {
		return toDto(buscar(id));
	}

	@Override
	public CvResponseDto crear(CvRequestDto requestDto) {
		Cv e = new Cv();
		Alumno alumno = alumnoRepository.findById(requestDto.idAlumno())
				.orElseThrow(() -> new ResourceNotFoundException("Alumno no encontrado"));
		if (cvRepository.existsByAlumno_Id(alumno.getId()))
			throw new ResponseStatusException(HttpStatus.CONFLICT, "El alumno ya tiene CV");
		e.setAlumno(alumno);
		mapToEntity(requestDto, e);
		return toDto(cvRepository.save(e));
	}

	@Override
	public CvResponseDto actualizarPorId(Long id, CvRequestDto requestDto) {
		Cv e = buscar(id);
		if (!e.getAlumno().getId().equals(requestDto.idAlumno()))
			throw new IllegalArgumentException("No se puede cambiar el alumno");
		e.setFechaActualizacion(LocalDate.now());
		mapToEntity(requestDto, e);
		return toDto(cvRepository.save(e));
	}

	@Override
	public void borrarPorId(Long id) {
		Cv e = buscar(id);
		cvRepository.delete(e);
	}

	@Override
	public CvResponseDto obtenerPorAlumno(Long idAlumno) {
		return toDto(cvRepository.findByAlumno_Id(idAlumno)
				.orElseThrow(() -> new ResourceNotFoundException("CV no encontrado")));
	}

	@Override
	public CvResponseDto asociarAptitud(Long id, Long idAptitud) {
		Cv cv = buscar(id);
		Aptitud aptitud = aptitudRepository.findById(idAptitud)
				.orElseThrow(() -> new ResourceNotFoundException("Aptitud no encontrada"));
		cv.getAptitudes().add(aptitud);
		cv.setFechaActualizacion(LocalDate.now());
		return toDto(cvRepository.save(cv));
	}

	@Override
	public CvResponseDto quitarAptitud(Long id, Long idAptitud) {
		Cv cv = buscar(id);
		cv.getAptitudes().removeIf(a -> a.getId().equals(idAptitud));
		cv.setFechaActualizacion(LocalDate.now());
		return toDto(cvRepository.save(cv));
	}
}
