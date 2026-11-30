package edu.altair.crm.controller;

import java.util.List;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import edu.altair.crm.dtos.*;
import edu.altair.crm.services.FormacionService;

@RestController
@RequestMapping("/api/formacion")
public class FormacionController {

	private final FormacionService formacionService;

	public FormacionController(FormacionService formacionService) {
		super();
		this.formacionService = formacionService;
	}

	@GetMapping
	public ResponseEntity<List<FormacionResponseDto>> obtenerTodos() {
		return ResponseEntity.ok(formacionService.obtenerTodos());
	}

	@GetMapping("/{id}")
	public ResponseEntity<FormacionResponseDto> obtenerPorId(@PathVariable Long id) {
		return ResponseEntity.ok(formacionService.obtenerPorId(id));
	}

	@PostMapping
	public ResponseEntity<FormacionResponseDto> crear(@Valid @RequestBody FormacionRequestDto requestDto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(formacionService.crear(requestDto));
	}

	@PutMapping("/{id}")
	public ResponseEntity<FormacionResponseDto> actualizarPorId(@PathVariable Long id,
			@Valid @RequestBody FormacionRequestDto requestDto) {
		return ResponseEntity.ok(formacionService.actualizarPorId(id, requestDto));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> borrarPorId(@PathVariable Long id) {
		formacionService.borrarPorId(id);
		return ResponseEntity.noContent().build();
	}

	@GetMapping("/cv/{idCv}")
	public ResponseEntity<List<FormacionResponseDto>> obtenerPorCv(@PathVariable Long idCv) {
		return ResponseEntity.ok(formacionService.obtenerPorCv(idCv));
	}
}
