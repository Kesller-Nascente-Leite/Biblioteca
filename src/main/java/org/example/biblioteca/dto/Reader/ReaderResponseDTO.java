package org.example.biblioteca.dto.Reader;

import jakarta.validation.constraints.NotBlank;

public record ReaderResponseDTO(
        @NotBlank(message = "Validação de mensagem: Por favor, inserir uma mensagem de retorno.")
        String mensagem,

        String name,

        String email

) {
}
