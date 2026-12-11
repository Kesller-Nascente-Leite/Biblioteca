package org.example.biblioteca.repository;

import org.example.biblioteca.Enum.CopyStatus;
import org.example.biblioteca.entity.Author;
import org.example.biblioteca.entity.Copy;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuthorRepository extends JpaRepository<Author, Long> {

    //List<Copy> findByStatus(CopyStatus copyStatus);

}
