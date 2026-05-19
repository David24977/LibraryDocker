package com.david.library_docker.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 50, nullable = false)
    private String titulo;
    @Column(length = 100, nullable = false)
    private String autor;
    @Column(nullable = false)
    private Boolean prestado = false;
    @Column(columnDefinition = "TEXT")
    private String informacion;
}

