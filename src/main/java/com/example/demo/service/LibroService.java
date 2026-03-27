package com.example.demo.service;

import com.example.demo.entity.Libro;
import java.util.List;

public interface LibroService {
    List<Libro> findAll();
    Libro findById(Long id);
    Libro save(Libro libro);
    Libro update(Long id, Libro libro);
    Libro patch(Long id, Libro libro);
    void delete(Long id);
}
