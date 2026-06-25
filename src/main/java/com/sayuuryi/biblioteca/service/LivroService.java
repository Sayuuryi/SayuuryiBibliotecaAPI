package com.sayuuryi.biblioteca.service;

import com.sayuuryi.biblioteca.dto.LivroRequest;
import com.sayuuryi.biblioteca.exception.ApiException;
import com.sayuuryi.biblioteca.model.Autor;
import com.sayuuryi.biblioteca.model.Categoria;
import com.sayuuryi.biblioteca.model.Livro;
import com.sayuuryi.biblioteca.model.StatusLivro;
import com.sayuuryi.biblioteca.repository.AutorRepository;
import com.sayuuryi.biblioteca.repository.CategoriaRepository;
import com.sayuuryi.biblioteca.repository.LivroRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {

    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;
    private final CategoriaRepository categoriaRepository;

    public LivroService(LivroRepository livroRepository, AutorRepository autorRepository, CategoriaRepository categoriaRepository) {
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public List<Livro> listar() {
        return livroRepository.findAll();
    }

    public Livro buscar(Long id) {
        return livroRepository.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Livro nao encontrado"));
    }

    public Livro cadastrar(LivroRequest request) {
        if (livroRepository.existsByIsbn(request.getIsbn())) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "ISBN ja cadastrado");
        }

        Autor autor = autorRepository.findById(request.getAutorId())
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Autor nao encontrado"));

        Categoria categoria = categoriaRepository.findById(request.getCategoriaId())
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Categoria nao encontrada"));

        Livro livro = new Livro();
        livro.setTitulo(request.getTitulo());
        livro.setIsbn(request.getIsbn());
        livro.setAnoPublicacao(request.getAnoPublicacao());
        livro.setStatus(StatusLivro.DISPONIVEL);
        livro.setAutor(autor);
        livro.setCategoria(categoria);

        return livroRepository.save(livro);
    }
}
