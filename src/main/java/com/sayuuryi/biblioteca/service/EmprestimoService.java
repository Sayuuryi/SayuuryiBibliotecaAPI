package com.sayuuryi.biblioteca.service;

import com.sayuuryi.biblioteca.dto.EmprestimoRequest;
import com.sayuuryi.biblioteca.exception.ApiException;
import com.sayuuryi.biblioteca.model.Emprestimo;
import com.sayuuryi.biblioteca.model.Livro;
import com.sayuuryi.biblioteca.model.Membro;
import com.sayuuryi.biblioteca.model.StatusLivro;
import com.sayuuryi.biblioteca.repository.EmprestimoRepository;
import com.sayuuryi.biblioteca.repository.LivroRepository;
import com.sayuuryi.biblioteca.repository.MembroRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class EmprestimoService {

    private final EmprestimoRepository emprestimoRepository;
    private final LivroRepository livroRepository;
    private final MembroRepository membroRepository;

    public EmprestimoService(EmprestimoRepository emprestimoRepository, LivroRepository livroRepository, MembroRepository membroRepository) {
        this.emprestimoRepository = emprestimoRepository;
        this.livroRepository = livroRepository;
        this.membroRepository = membroRepository;
    }

    public List<Emprestimo> listarAtivos() {
        return emprestimoRepository.findByDataDevolucaoIsNull();
    }

    public Emprestimo buscar(Long id) {
        return emprestimoRepository.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Emprestimo nao encontrado"));
    }

    @Transactional
    public Emprestimo realizar(EmprestimoRequest request) {
        Livro livro = livroRepository.findById(request.getLivroId())
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Livro nao encontrado"));

        Membro membro = membroRepository.findById(request.getMembroId())
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Membro nao encontrado"));

        long ativosDoMembro = emprestimoRepository.countByMembroIdAndDataDevolucaoIsNull(membro.getId());

        if (ativosDoMembro >= 3) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Membro ja possui 3 emprestimos ativos");
        }

        boolean livroComEmprestimoAtivo = emprestimoRepository.existsByLivroIdAndDataDevolucaoIsNull(livro.getId());

        if (livro.getStatus() != StatusLivro.DISPONIVEL || livroComEmprestimoAtivo) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Livro nao esta disponivel");
        }

        livro.emprestar();

        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setLivro(livro);
        emprestimo.setMembro(membro);
        emprestimo.setDataEmprestimo(LocalDate.now());

        livroRepository.save(livro);
        return emprestimoRepository.save(emprestimo);
    }

    @Transactional
    public Emprestimo devolver(Long id) {
        Emprestimo emprestimo = buscar(id);

        if (!emprestimo.estaAtivo()) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Emprestimo ja foi devolvido");
        }

        emprestimo.setDataDevolucao(LocalDate.now());
        emprestimo.getLivro().devolver();

        livroRepository.save(emprestimo.getLivro());
        return emprestimoRepository.save(emprestimo);
    }
}
