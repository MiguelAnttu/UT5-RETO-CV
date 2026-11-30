package edu.altair.crm.controller;

import java.util.List;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import edu.altair.crm.dtos.*;
import edu.altair.crm.services.CvService;


@RestController
@RequestMapping("/api/cv")

public class CvController {

	private final CvService cvService;

	public CvController(CvService cvService) {
		super();
		this.cvService = cvService;
	}

	@GetMapping
	public ResponseEntity<List<CvResponseDto>> obtenerTodos() {
		return ResponseEntity.ok(cvService.obtenerTodos());
	}

	@GetMapping("/{id}")
	public ResponseEntity<CvResponseDto> obtenerPorId(@PathVariable Long id) {
		return ResponseEntity.ok(cvService.obtenerPorId(id));
	}

	@PostMapping
	public ResponseEntity<CvResponseDto> crear(@Valid @RequestBody CvRequestDto requestDto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(cvService.crear(requestDto));
	}

	@PutMapping("/{id}")
	public ResponseEntity<CvResponseDto> actualizarPorId(@PathVariable Long id,
			@Valid @RequestBody CvRequestDto requestDto) {
		return ResponseEntity.ok(cvService.actualizarPorId(id, requestDto));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> borrarPorId(@PathVariable Long id) {
		cvService.borrarPorId(id);
		return ResponseEntity.noContent().build();
	}

	@GetMapping("/alumno/{idAlumno}")
	public ResponseEntity<CvResponseDto> obtenerPorAlumno(@PathVariable Long idAlumno) {
		return ResponseEntity.ok(cvService.obtenerPorAlumno(idAlumno));
	}

	@PutMapping("/{id}/aptitudes/{idAptitud}")
	public ResponseEntity<CvResponseDto> asociarAptitud(@PathVariable Long id, @PathVariable Long idAptitud) {
		return ResponseEntity.ok(cvService.asociarAptitud(id, idAptitud));
	}

	@DeleteMapping("/{id}/aptitudes/{idAptitud}")
	public ResponseEntity<CvResponseDto> quitarAptitud(@PathVariable Long id, @PathVariable Long idAptitud) {
		return ResponseEntity.ok(cvService.quitarAptitud(id, idAptitud));
	}
}
