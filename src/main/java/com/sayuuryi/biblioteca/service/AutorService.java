package com.sayuuryi.biblioteca.service;

import com.sayuuryi.biblioteca.exception.ApiException;
import com.sayuuryi.biblioteca.model.Autor;
import com.sayuuryi.biblioteca.repository.AutorRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {

    private final AutorRepository autorRepository;

    public AutorService(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    public List<Autor> listar() {
        return autorRepository.findAll();
    }

    public Autor buscar(Long id) {
        return autorRepository.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Autor nao encontrado"));
    }

    public Autor salvar(Autor autor) {
        return autorRepository.save(autor);
    }
}
