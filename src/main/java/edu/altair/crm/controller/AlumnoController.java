package edu.altair.crm.controller;

import java.util.List;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import edu.altair.crm.dtos.*;
import edu.altair.crm.services.AlumnoService;


@RestController
@RequestMapping("/api/alumno")

public class AlumnoController {

	private final AlumnoService alumnoService;

	public AlumnoController(AlumnoService alumnoService) {
		super();
		this.alumnoService = alumnoService;
	}

	@GetMapping
	public ResponseEntity<List<AlumnoResponseDto>> obtenerTodos() {
		return ResponseEntity.ok(alumnoService.obtenerTodos());
	}

	@GetMapping("/{id}")
	public ResponseEntity<AlumnoResponseDto> obtenerPorId(@PathVariable Long id) {
		return ResponseEntity.ok(alumnoService.obtenerPorId(id));
	}

	@PostMapping
	public ResponseEntity<AlumnoResponseDto> crear(@Valid @RequestBody AlumnoRequestDto requestDto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(alumnoService.crear(requestDto));
	}

	@PutMapping("/{id}")
	public ResponseEntity<AlumnoResponseDto> actualizarPorId(@PathVariable Long id,
			@Valid @RequestBody AlumnoRequestDto requestDto) {
		return ResponseEntity.ok(alumnoService.actualizarPorId(id, requestDto));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> borrarPorId(@PathVariable Long id) {
		alumnoService.borrarPorId(id);
		return ResponseEntity.noContent().build();
	}

}
