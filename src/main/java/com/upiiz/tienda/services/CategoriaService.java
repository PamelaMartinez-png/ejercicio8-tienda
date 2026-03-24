package com.upiiz.tienda.services;

import com.upiiz.tienda.dto.CategoriaDto;
import com.upiiz.tienda.models.Categoria;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {
    private List<Categoria> categorias = new ArrayList<>();
    private Long contadorId = 4L;

    public CategoriaService() {
        categorias.add(new Categoria(1L, "Deportes", "Artículos para actividad física"));
        categorias.add(new Categoria(2L, "Bebidas", "Refrescos y jugos"));
        categorias.add(new Categoria(3L, "Cultura", "Libros y música"));
    }

    public List<Categoria> getTodas() {
        return categorias;
    }

    public Optional<Categoria> getPorId(Long id) {
        return categorias.stream().filter(c -> c.getId().equals(id)).findFirst();
    }

    public Categoria crear(CategoriaDto dto) {
        Categoria nueva = new Categoria(contadorId++, dto.getNombre(), dto.getDescripcion());
        categorias.add(nueva);
        return nueva;
    }

    public void actualizar(Long id, CategoriaDto dto) {
        getPorId(id).ifPresent(c -> {
            c.setNombre(dto.getNombre());
            c.setDescripcion(dto.getDescripcion());
        });
    }

    public void eliminar(Long id) {
        categorias.removeIf(c -> c.getId().equals(id));
    }
}