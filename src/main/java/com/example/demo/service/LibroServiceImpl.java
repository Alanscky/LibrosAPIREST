package com.example.demo.service;

import com.example.demo.entity.Libro;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroServiceImpl implements LibroService {

    private final LibroRepository repository;

    public LibroServiceImpl(LibroRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Libro> findAll() {
        return repository.findAll();
    }

    @Override
    public Libro findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Libro no encontrado"));
    }

    @Override
    public Libro save(Libro libro) {
        return repository.save(libro);
    }

    @Override
    public Libro update(Long id, Libro libro) {
        Libro existente = findById(id);

        existente.setTitulo(libro.getTitulo());
        existente.setAutor(libro.getAutor());
        existente.setEditorial(libro.getEditorial());
        existente.setCorreoEditorial(libro.getCorreoEditorial());
        existente.setPrecio(libro.getPrecio());
        existente.setGenero(libro.getGenero());

        return repository.save(existente);
    }

    @Override
    public Libro patch(Long id, Libro libro) {
        Libro existente = findById(id);

        if (libro.getTitulo() != null) existente.setTitulo(libro.getTitulo());
        if (libro.getAutor() != null) existente.setAutor(libro.getAutor());
        if (libro.getEditorial() != null) existente.setEditorial(libro.getEditorial());
        if (libro.getCorreoEditorial() != null) existente.setCorreoEditorial(libro.getCorreoEditorial());
        if (libro.getPrecio() != null) existente.setPrecio(libro.getPrecio());
        if (libro.getGenero() != null) existente.setGenero(libro.getGenero());

        return repository.save(existente);
    }

    @Override
    public void delete(Long id) {
        Libro libro = findById(id);
        repository.delete(libro);
    }
}