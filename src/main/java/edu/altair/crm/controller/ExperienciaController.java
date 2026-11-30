package edu.altair.crm.controller;

import java.util.List;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import edu.altair.crm.dtos.*;
import edu.altair.crm.services.ExperienciaService;


@RestController
@RequestMapping("/api/experiencia")

public class ExperienciaController {

	private final ExperienciaService experienciaService;

	public ExperienciaController(ExperienciaService experienciaService) {
		super();
		this.experienciaService = experienciaService;
	}

	@GetMapping
	public ResponseEntity<List<ExperienciaResponseDto>> obtenerTodos() {
		return ResponseEntity.ok(experienciaService.obtenerTodos());
	}

	@GetMapping("/{id}")
	public ResponseEntity<ExperienciaResponseDto> obtenerPorId(@PathVariable Long id) {
		return ResponseEntity.ok(experienciaService.obtenerPorId(id));
	}

	@PostMapping
	public ResponseEntity<ExperienciaResponseDto> crear(@Valid @RequestBody ExperienciaRequestDto requestDto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(experienciaService.crear(requestDto));
	}

	@PutMapping("/{id}")
	public ResponseEntity<ExperienciaResponseDto> actualizarPorId(@PathVariable Long id,
			@Valid @RequestBody ExperienciaRequestDto requestDto) {
		return ResponseEntity.ok(experienciaService.actualizarPorId(id, requestDto));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> borrarPorId(@PathVariable Long id) {
		experienciaService.borrarPorId(id);
		return ResponseEntity.noContent().build();
	}

	@GetMapping("/cv/{idCv}")
	public ResponseEntity<List<ExperienciaResponseDto>> obtenerPorCv(@PathVariable Long idCv) {
		return ResponseEntity.ok(experienciaService.obtenerPorCv(idCv));
	}
}
