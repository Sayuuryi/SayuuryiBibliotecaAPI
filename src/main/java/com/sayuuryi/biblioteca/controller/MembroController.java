package com.sayuuryi.biblioteca.controller;

import com.sayuuryi.biblioteca.model.Membro;
import com.sayuuryi.biblioteca.service.MembroService;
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
@RequestMapping("/membros")
public class MembroController {

    private final MembroService membroService;

    public MembroController(MembroService membroService) {
        this.membroService = membroService;
    }

    @GetMapping
    public List<Membro> listar() {
        return membroService.listar();
    }

    @GetMapping("/{id}")
    public Membro buscar(@PathVariable Long id) {
        return membroService.buscar(id);
    }

    @PostMapping
    public ResponseEntity<Membro> cadastrar(@Valid @RequestBody Membro membro) {
        Membro membroSalvo = membroService.salvar(membro);
        return ResponseEntity.status(HttpStatus.CREATED).body(membroSalvo);
    }
}
