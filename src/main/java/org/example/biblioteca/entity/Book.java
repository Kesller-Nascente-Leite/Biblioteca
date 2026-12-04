package org.example.biblioteca.entity;

import jakarta.persistence.*;
import lombok.*;
import org.example.biblioteca.common.BaseEntity;
import org.example.biblioteca.exception.YearPublicationInvalidException;

import java.time.Year;
import java.util.Set;

@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = true)
@Entity
@Table(name = "tb_books")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class Book extends BaseEntity {

    @Column(nullable = false)
    private String title;

    //International Standard Book Number
    @Column(nullable = false, unique = true, length = 13)
    private String isbn;

    @Column(name = "year_publication")
    private Integer yearPublication;

    @ManyToMany(mappedBy = "authors")
    private Set<Author> authors;

    @PrePersist
    public void year(){
        if(this.yearPublication > Year.now().getValue()){
            throw new YearPublicationInvalidException("Ano de publicação inválido");
        }
    }

}
