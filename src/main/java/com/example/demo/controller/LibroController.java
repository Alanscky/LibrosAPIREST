package com.example.demo.controller;

import com.example.demo.entity.Libro;
import com.example.demo.service.LibroService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    private final LibroService service;

    public LibroController(LibroService service) {
        this.service = service;
    }

    @GetMapping
    public List<Libro> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Libro getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Libro create(@Valid @RequestBody Libro libro) {
        return service.save(libro);
    }

    @PutMapping("/{id}")
    public Libro update(@PathVariable Long id, @Valid @RequestBody Libro libro) {
        return service.update(id, libro);
    }

    @PatchMapping("/{id}")
    public Libro patch(@PathVariable Long id, @RequestBody Libro libro) {
        return service.patch(id, libro);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
