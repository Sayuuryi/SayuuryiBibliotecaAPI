package com.sayuuryi.biblioteca.service;

import com.sayuuryi.biblioteca.exception.ApiException;
import com.sayuuryi.biblioteca.model.Membro;
import com.sayuuryi.biblioteca.repository.MembroRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MembroService {

    private final MembroRepository membroRepository;

    public MembroService(MembroRepository membroRepository) {
        this.membroRepository = membroRepository;
    }

    public List<Membro> listar() {
        return membroRepository.findAll();
    }

    public Membro buscar(Long id) {
        return membroRepository.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Membro nao encontrado"));
    }

    public Membro salvar(Membro membro) {
        return membroRepository.save(membro);
    }
}
