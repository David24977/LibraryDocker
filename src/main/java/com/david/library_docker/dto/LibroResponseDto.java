package com.david.library_docker.dto;

public record LibroResponseDto(
        Long id,
        String titulo,
        String autor,
        Boolean prestado,
        String informacion
) {
}
