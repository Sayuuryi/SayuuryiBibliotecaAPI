package com.sayuuryi.biblioteca.repository;

import com.sayuuryi.biblioteca.model.Emprestimo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {
    long countByMembroIdAndDataDevolucaoIsNull(Long membroId);

    boolean existsByLivroIdAndDataDevolucaoIsNull(Long livroId);

    List<Emprestimo> findByDataDevolucaoIsNull();
}
