package org.example.biblioteca.entity;

import jakarta.persistence.*;
import lombok.*;
import org.example.biblioteca.common.BaseEntity;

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

}
