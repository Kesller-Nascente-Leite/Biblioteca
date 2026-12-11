package org.example.biblioteca.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.biblioteca.dto.Reader.ReaderRequestDTO;
import org.example.biblioteca.dto.Reader.ReaderResponseDTO;
import org.example.biblioteca.entity.Reader;
import org.example.biblioteca.exception.CpfNotFoundException;
import org.example.biblioteca.repository.ReaderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReaderService {

    private final ReaderRepository readerRepository;

    @Transactional
    public ReaderResponseDTO save(ReaderRequestDTO data
    ) {
        Reader reader = Reader.builder()
                .name(data.name())
                .email(data.email())
                .cpf(data.cpf())
                .build();
        if (readerRepository.existsByCpf(data.cpf())) {
            log.warn("Validação de Cpf: Cadastro existente no sistema");
            throw new RuntimeException(
                    "Esté cpf já foi cadastrado"
            );
        }
        if (readerRepository.existsByEmail(data.email())) {
            log.warn("Validação de email: E-mail já cadastrado.");
            throw new RuntimeException(
                    "Esté e-mail já está cadastrado."
            );
        }

        String cleanCpf = data.cpf().replaceAll("\\D", "");
        reader.setCpf(cleanCpf);
        Reader savedReader = readerRepository.save(reader);

        return new ReaderResponseDTO("Leitor salvo com sucesso!", savedReader.getName(), savedReader.getEmail());

    }

    @Transactional
    public ReaderResponseDTO findById(Long id) {
        Reader reader = readerRepository.findById(id).orElse(null);
        if (reader == null) {
            log.warn("Erro de Leitor: Leitor não encontrado");
            throw new RuntimeException("Leitor não encontrado");
        }

        return new ReaderResponseDTO("Leitor encontrado", reader.getName(), reader.getEmail());
    }

    @Transactional
    public List<ReaderResponseDTO> findAll() {

        return readerRepository
                .findAll()
                .stream()
                .map(
                    reader -> new ReaderResponseDTO(
                            "Leitor número "+reader.getId(),
                            reader.getName(),
                            reader.getEmail()
                    )
                )
                .toList();
    }

    @Transactional
    public ReaderResponseDTO findByCpf(String cpf) {
        Optional<Reader> reader = readerRepository.findByCpf(cpf);
        if (reader.isEmpty()) {
            log.warn("Busca por CPF: Cpf não encontrado");
            throw new CpfNotFoundException("Cpf não encontrado");
        }
        return new ReaderResponseDTO("Leitor encontrado", reader.get().getName(), reader.get().getEmail());
    }
}
