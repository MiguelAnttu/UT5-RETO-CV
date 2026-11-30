package edu.altair.crm.dtos;

import jakarta.validation.constraints.*;

public record AptitudRequestDto(

		@NotBlank @Size(max = 100) String nombre, @Size(max = 255) String descripcion

) {
}
