package org.example.biblioteca.entity;

import jakarta.persistence.*;
import lombok.*;
import org.example.biblioteca.common.BaseEntity;

import java.util.HashSet;
import java.util.Set;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "tb_author")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Author extends BaseEntity {

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String biography;

    @Builder.Default
    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<BookAuthor> bookAuthors = new HashSet<>();

}
