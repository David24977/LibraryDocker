package com.david.library_docker.controller;

import com.david.library_docker.dto.LibroRequestDto;
import com.david.library_docker.dto.LibroResponseDto;
import com.david.library_docker.dto.ModificarLibroRequestDto;
import com.david.library_docker.service.LibroService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/libros")
public class LibroController {
    private final LibroService libroService;

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    @GetMapping
    public List<LibroResponseDto> listarLibros(){
        return libroService.listarLibros();
    }

    @PostMapping
    public LibroResponseDto crearLibros(@Valid @RequestBody LibroRequestDto libroRequestDto){
        return libroService.crearLibros(libroRequestDto);
    }

    @PatchMapping("/{id}")
    public LibroResponseDto modificarLibros(@PathVariable Long id, @RequestBody ModificarLibroRequestDto modificarLibroRequestDto){
        return libroService.modificarLibros(id, modificarLibroRequestDto);
    }

    @DeleteMapping("/{id}")
    public LibroResponseDto eliminarLibros(@PathVariable Long id){
        return libroService.eliminarLibros(id);
    }
}
