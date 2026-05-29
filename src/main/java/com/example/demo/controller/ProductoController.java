package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Producto;
import com.example.demo.repository.ProductoRepository;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoRepository repo;

    public ProductoController(ProductoRepository repo) {
        this.repo = repo;
    }

    // LISTAR TODOS
    @GetMapping
    public List<Producto> all() {
        return repo.findAll();
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public Producto get(@PathVariable Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    // CREAR
    @PostMapping
    public Producto create(@RequestBody Producto p) {
        return repo.save(p);
    }

    // ACTUALIZAR
    @PutMapping("/{id}")
    public Producto update(@PathVariable Long id, @RequestBody Producto p) {

        Producto ex = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        ex.setNombre(p.getNombre());
        ex.setPrecio(p.getPrecio());

        return repo.save(ex);
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}