package com.example.nota.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "notas")

@Data
@NoArgsConstructor
@AllArgsConstructor

public class Nota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    private String contenido;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;
}