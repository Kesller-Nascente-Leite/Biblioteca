package org.example.biblioteca.repository;

import org.example.biblioteca.entity.Book;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {

    Optional<Book> findByIsbn(String isbn);

    List<Book> findByTitleContainingIgnoreCase(String title);

    List<Book> findByYearPublication(Integer year);

    Page<Book> findAllBook(@NonNull Pageable pageable);

    // Mesma cooisa que faz a procura por titulo acima, mas com o JPQL
    /*
    @Query("SELECT b FROM Book b WHERE b.title LIKE %:title%")
    List<Book> searchByTitle(@Param("title") String title);
     */

}
