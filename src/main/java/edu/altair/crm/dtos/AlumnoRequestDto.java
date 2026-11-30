package edu.altair.crm.dtos;

import jakarta.validation.constraints.*;

public record AlumnoRequestDto(@NotBlank @Size(max = 20) String dni, @NotBlank @Size(max = 100) String nombre,
		@NotBlank @Size(max = 150) String apellidos, @NotBlank @Email @Size(max = 150) String email,
		@Size(max = 25) String telefono) {
}
