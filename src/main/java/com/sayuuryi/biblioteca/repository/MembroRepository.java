package com.sayuuryi.biblioteca.repository;

import com.sayuuryi.biblioteca.model.Membro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MembroRepository extends JpaRepository<Membro, Long> {
}
