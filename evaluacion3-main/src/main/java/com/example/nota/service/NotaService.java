package com.example.nota.service;

import com.example.nota.model.Nota;
import com.example.nota.repository.NotaRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotaService {
    //intento de DTO
    private Long usuarioId;
    private final NotaRepository notaRepository;

    public NotaService(NotaRepository notaRepository) {
        this.notaRepository = notaRepository;
    }

    // LISTAR
    public List<Nota> listarTodas() {
        return notaRepository.findAll();
    }

    // BUSCAR POR ID
    public Nota buscarPorId(Long id) {
        return notaRepository.findById(id).orElse(null);
    }

    // GUARDAR
    public Nota guardar(Nota nota) {
        return notaRepository.save(nota);
    }

    // ACTUALIZAR
    public Nota actualizar(Long id, Nota notaNueva) {

        Nota nota = notaRepository.findById(id).orElse(null);

        if (nota != null) {
            nota.setTitulo(notaNueva.getTitulo());
            nota.setContenido(notaNueva.getContenido());

            return notaRepository.save(nota);
        }

        return null;
    }

    // ELIMINAR
    public void eliminar(Long id) {
        notaRepository.deleteById(id);
    }

}