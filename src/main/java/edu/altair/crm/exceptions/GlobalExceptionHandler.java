package edu.altair.crm.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.converter.HttpMessageNotReadableException;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<Map<String, Object>> handleNotFound(ResourceNotFoundException ex) {

		Map<String, Object> body = new LinkedHashMap<>();

		body.put("timestamp", LocalDateTime.now().toString());
		body.put("status", 404);
		body.put("error", "Not Found");
		body.put("message", ex.getMessage());

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<Map<String, Object>> handleBadRequest(IllegalArgumentException ex) {

		Map<String, Object> body = new LinkedHashMap<>();

		body.put("timestamp", LocalDateTime.now().toString());
		body.put("status", 400);
		body.put("error", "Bad Request");
		body.put("message", ex.getMessage());

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, Object>> handleValidation(MethodArgumentNotValidException ex) {

		Map<String, Object> body = new LinkedHashMap<>();

		body.put("timestamp", LocalDateTime.now().toString());
		body.put("status", 400);
		body.put("error", "Bad Request");
		body.put("message", "Los datos introducidos no son validos");

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
	}

	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<Map<String, Object>> handleJson(HttpMessageNotReadableException ex) {

		Map<String, Object> body = new LinkedHashMap<>();

		body.put("timestamp", LocalDateTime.now().toString());
		body.put("status", 400);
		body.put("error", "Bad Request");
		body.put("message", "El JSON introducido no es correcto");

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
	}

	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<Map<String, Object>> handleConflict(DataIntegrityViolationException ex) {

		Map<String, Object> body = new LinkedHashMap<>();

		body.put("timestamp", LocalDateTime.now().toString());
		body.put("status", 409);
		body.put("error", "Conflict");
		body.put("message", "Registro duplicado o relacionado con otros datos");

		return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
	}

	@ExceptionHandler(ResponseStatusException.class)
	public ResponseEntity<Map<String, Object>> handleStatus(ResponseStatusException ex) {

		Map<String, Object> body = new LinkedHashMap<>();

		body.put("timestamp", LocalDateTime.now().toString());
		body.put("status", ex.getStatusCode().value());
		body.put("error", "Error en la peticion");
		body.put("message", ex.getReason());

		return ResponseEntity.status(ex.getStatusCode()).body(body);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<Map<String, Object>> handleGeneral(Exception ex) {

		Map<String, Object> body = new LinkedHashMap<>();

		body.put("timestamp", LocalDateTime.now().toString());
		body.put("status", 500);
		body.put("error", "Internal Server Error");
		body.put("message", "Error interno del servidor");

		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
	}
}