package org.example.biblioteca.repository;

import org.example.biblioteca.entity.Reader;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ReaderRepository extends JpaRepository<Reader, Long> {

    Optional<Reader> findByCpf(String cpf);

    List<Reader> findByNameContainingIgnoreCase(String name);

    boolean existsByEmail(String email);

    boolean existsByCpf(String cpf);
}
