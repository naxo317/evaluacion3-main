package com.example.nota.controller;

import com.example.nota.dto.NotaRequestDTO;
import com.example.nota.model.Nota;
import com.example.nota.model.Usuario;
import com.example.nota.service.NotaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notas")
public class NotaController {

    private final NotaService notaService;

    public NotaController(NotaService notaService) {
        this.notaService = notaService;
    }

    @GetMapping
    public List<Nota> listarNotas() {
        return notaService.listarTodas();
    }

    @GetMapping("/{id}")
    public Nota obtenerNota(@PathVariable Long id) {
        return notaService.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Nota crearNota(@Valid @RequestBody NotaRequestDTO dto) {


        Nota nota = new Nota();
        nota.setTitulo(dto.getTitulo());
        nota.setContenido(dto.getContenido());

        Usuario usuario = new Usuario();
        usuario.setId(dto.getUsuarioId());

        nota.setUsuario(usuario);

        return notaService.guardar(nota);
    }

    @PutMapping("/{id}")
    public Nota actualizarNota(
            @PathVariable Long id,
            @Valid @RequestBody NotaRequestDTO dto) {

        Nota notaActualizada = new Nota();
        notaActualizada.setTitulo(dto.getTitulo());
        notaActualizada.setContenido(dto.getContenido());

        return notaService.actualizar(id, notaActualizada);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminarNota(@PathVariable Long id) {
        notaService.eliminar(id);
    }
}