package com.david.library_docker.service;

import com.david.library_docker.dto.LibroRequestDto;
import com.david.library_docker.dto.LibroResponseDto;
import com.david.library_docker.dto.ModificarLibroRequestDto;

import java.util.List;

public interface LibroService {
List<LibroResponseDto> listarLibros();

LibroResponseDto crearLibros(LibroRequestDto libroRequestDto);

LibroResponseDto modificarLibros(Long id, ModificarLibroRequestDto libroRequestDto);

LibroResponseDto eliminarLibros(Long id);
}
