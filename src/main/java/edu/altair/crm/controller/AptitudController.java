package edu.altair.crm.controller;

import java.util.List;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import edu.altair.crm.dtos.*;
import edu.altair.crm.services.AptitudService;

@RestController
@RequestMapping("/api/aptitud")
public class AptitudController {

	private final AptitudService aptitudService;

	public AptitudController(AptitudService aptitudService) {
		super();
		this.aptitudService = aptitudService;
	}

	@GetMapping
	public ResponseEntity<List<AptitudResponseDto>> obtenerTodos() {
		return ResponseEntity.ok(aptitudService.obtenerTodos());
	}

	@GetMapping("/{id}")
	public ResponseEntity<AptitudResponseDto> obtenerPorId(@PathVariable Long id) {
		return ResponseEntity.ok(aptitudService.obtenerPorId(id));
	}

	@PostMapping
	public ResponseEntity<AptitudResponseDto> crear(@Valid @RequestBody AptitudRequestDto requestDto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(aptitudService.crear(requestDto));
	}

	@PutMapping("/{id}")
	public ResponseEntity<AptitudResponseDto> actualizarPorId(@PathVariable Long id,
			@Valid @RequestBody AptitudRequestDto requestDto) {
		return ResponseEntity.ok(aptitudService.actualizarPorId(id, requestDto));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> borrarPorId(@PathVariable Long id) {
		aptitudService.borrarPorId(id);
		return ResponseEntity.noContent().build();
	}

}
