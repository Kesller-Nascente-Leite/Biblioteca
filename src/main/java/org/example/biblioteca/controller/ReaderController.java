package org.example.biblioteca.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.biblioteca.dto.Reader.ReaderRequestDTO;
import org.example.biblioteca.dto.Reader.ReaderResponseDTO;
import org.example.biblioteca.entity.Reader;
import org.example.biblioteca.service.ReaderService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ReaderController {

    //Proximo objetivo
    //- findById(Long id): busca um leitor pelo identificador.
    //- findAll(): retorna todos os leitores.
    //- findByCpf(String cpf): busca um leitor pelo CPF.

    private final ReaderService readerService;

    @GetMapping("/readers/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ReaderResponseDTO findById(@PathVariable("id") Long id){
        return readerService.findById(id);
    }

    @GetMapping("/readers/cpf/{cpf}")
    @ResponseStatus(HttpStatus.OK)
    public ReaderResponseDTO findByCpf(@PathVariable("cpf") String cpf){
        return readerService.findByCpf(cpf);
    }

    @GetMapping("/readers")
    public List<ReaderResponseDTO> findAll(){
          return readerService.findAll();
    }

    @PostMapping("/readers/save-reader")
    @ResponseStatus(HttpStatus.CREATED)
    public ReaderResponseDTO save(@RequestBody @Valid ReaderRequestDTO data) {
        return readerService.save(data);
    }

}
