package org.example.biblioteca.entity;

import jakarta.persistence.*;
import lombok.*;
import org.example.biblioteca.common.BaseEntity;

@EqualsAndHashCode(callSuper = true)
@Entity
// Proteção contra duplicação de dados
@Table(
        name = "tb_book_author",
        uniqueConstraints = @UniqueConstraint(columnNames = {"id_author", "id_book"})
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookAuthor extends BaseEntity {


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "author_id", nullable = false)
    private Author author;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;
}
