package org.example.biblioteca.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.biblioteca.component.CpfValidator;
import org.example.biblioteca.entity.Reader;
import org.example.biblioteca.repository.ReaderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReaderService {

    private final ReaderRepository readerRepository;
    private final CpfValidator cpfValidator;

    @Transactional
    public Reader save(Reader reader) {
        if (cpfValidator.validator(reader.getCpf())) {
            log.warn("Cadastro rejeitado: CPF inválido informado");
        }
        if (readerRepository.existsByCpf(reader.getCpf())) {
            log.warn("Validação de Cpf: Cadastro existente no sistema");
            throw new RuntimeException(
                    "Esté cpf já foi cadastrado"
            );
        }
        if (readerRepository.existsByEmail(reader.getEmail())) {
            log.warn("Validação de email: E-mail já cadastrado.");
            throw new RuntimeException(
                    "Esté e-mail já está cadastrado."
            );
        }
        return readerRepository.save(
                reader
        );
    }

}
