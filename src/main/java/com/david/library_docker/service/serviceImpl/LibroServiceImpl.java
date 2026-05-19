package com.david.library_docker.service.serviceImpl;

import com.david.library_docker.dto.LibroRequestDto;
import com.david.library_docker.dto.LibroResponseDto;
import com.david.library_docker.dto.ModificarLibroRequestDto;
import com.david.library_docker.model.Libro;
import com.david.library_docker.repository.LibroRepository;
import com.david.library_docker.service.LibroService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.david.library_docker.prompt.AIPrompt;

import java.util.List;

@Service
public class LibroServiceImpl implements LibroService {
    private final LibroRepository libroRepository;
    private final ChatClient chatClient;

    public LibroServiceImpl(LibroRepository libroRepository, ChatClient chatClient) {
        this.libroRepository = libroRepository;
        this.chatClient = chatClient;
    }

    @Override
    public List<LibroResponseDto> listarLibros() {
        return libroRepository.findAll()
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Override
    public LibroResponseDto crearLibros(LibroRequestDto libroRequestDto) {

       Libro libro = new Libro();
       libro.setTitulo(libroRequestDto.titulo());
       libro.setAutor(libroRequestDto.autor());
       libro.setInformacion(informationResponse(libro.getTitulo(), libro.getAutor()));
       Libro libroSave = libroRepository.save(libro);
       return toResponseDto(libroSave);
    }

    @Override
    public LibroResponseDto modificarLibros(Long id, ModificarLibroRequestDto modificarLibroRequestDto) {
        Libro libro = libroRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Libro con " + id + " no encontrado"
                ));

        if(modificarLibroRequestDto.prestado() != null) {
            libro.setPrestado(modificarLibroRequestDto.prestado());
        }

        Libro libroSave= libroRepository.save(libro);

        return toResponseDto(libroSave);

    }

    @Override
    public LibroResponseDto eliminarLibros(Long id) {
        Libro libro = libroRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Libro con " + id + " no encontrado"
                ));

        libroRepository.delete(libro);

        return toResponseDto(libro);
    }

    private LibroResponseDto toResponseDto(Libro libro){

        return new LibroResponseDto(
                libro.getId(),
                libro.getTitulo(),
                libro.getAutor(),
                libro.getPrestado(),
                libro.getInformacion()
        );
    }

    private String informationResponse(String titulo, String autor){
       String response = chatClient
                .prompt()
                .system(AIPrompt.SYSTEM_PROMPT)
                .user("Libro: " + titulo + " de " + autor)
                .call()
                .content();

        if (response == null || response.isBlank()) {
            throw new IllegalStateException("AI returned empty response");
        }

        return response.trim();

    }
}

