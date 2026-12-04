package org.example.biblioteca.entity;

import jakarta.persistence.*;
import lombok.*;
import org.example.biblioteca.Enum.ConservationCopy;
import org.example.biblioteca.Enum.CopyStatus;
import org.example.biblioteca.common.BaseEntity;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "tb_copy")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Copy extends BaseEntity {
    @Column(unique = true, nullable = false)
    private String code;

    @Enumerated(EnumType.STRING)
    @Column(name = "conservation_status", nullable = false)
    private ConservationCopy conservationStatus;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CopyStatus status;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "book_id")
    private Book book;

}
