package org.example.biblioteca.dto.Reader;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.br.CPF;

public record ReaderRequestDTO(
        @NotBlank(message = "Nome de usuário é obrigatório")
        String name,
        @NotBlank(message = "E-mail é obrigatório")
        @Email
        String email,
        @NotBlank(message = "CPF é obrigatório")
        @CPF(message = "CPF inválido")
        String cpf
) {
}
