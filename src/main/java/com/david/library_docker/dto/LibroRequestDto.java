package com.david.library_docker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LibroRequestDto(
        @Size(max = 50)
        @NotBlank
        String titulo,
        @Size(max = 100)
        @NotBlank
        String autor
) {
}
