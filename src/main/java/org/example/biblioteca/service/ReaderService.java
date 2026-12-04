package org.example.biblioteca.service;

import lombok.RequiredArgsConstructor;
import org.example.biblioteca.repository.ReaderRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReaderService {

    private final ReaderRepository readerRepository;


}
