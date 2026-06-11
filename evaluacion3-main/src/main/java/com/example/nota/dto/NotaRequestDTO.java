package com.example.nota.dto;

import jakarta.validation.constraints.NotBlank;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class NotaRequestDTO {

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 100, message = "El título no puede superar los 100 caracteres")
    private String titulo;

    @NotBlank(message = "El contenido es obligatorio")
    @Size(max = 255, message = "El contenido no puede superar los 255 caracteres")
    private String contenido;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public Long usuarioID;
}
