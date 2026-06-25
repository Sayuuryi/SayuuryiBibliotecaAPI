package com.sayuuryi.biblioteca.controller;

import com.sayuuryi.biblioteca.dto.LivroRequest;
import com.sayuuryi.biblioteca.model.Livro;
import com.sayuuryi.biblioteca.service.LivroService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/livros")
public class LivroController {

    private final LivroService livroService;

    public LivroController(LivroService livroService) {
        this.livroService = livroService;
    }

    @GetMapping
    public List<Livro> listar() {
        return livroService.listar();
    }

    @GetMapping("/{id}")
    public Livro buscar(@PathVariable Long id) {
        return livroService.buscar(id);
    }

    @PostMapping
    public ResponseEntity<Livro> cadastrar(@Valid @RequestBody LivroRequest request) {
        Livro livro = livroService.cadastrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(livro);
    }
}
