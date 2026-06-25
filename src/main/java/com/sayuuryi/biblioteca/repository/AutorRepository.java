package com.sayuuryi.biblioteca.repository;

import com.sayuuryi.biblioteca.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutorRepository extends JpaRepository<Autor, Long> {
}
