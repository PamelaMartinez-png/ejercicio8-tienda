package com.upiiz.tienda.services;

import com.upiiz.tienda.dto.ProductoDto;
import com.upiiz.tienda.models.Producto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {
    private List<Producto> productos = new ArrayList<>();
    private Long contadorId = 5L;

    public ProductoService() {
        productos.add(new Producto(1L, "Raqueta", 450.00f, "Deportes"));
        productos.add(new Producto(2L, "Caminadora", 7500.00f, "Deportes"));
        productos.add(new Producto(3L, "Coca-Cola", 25.00f, "Bebidas"));
        productos.add(new Producto(4L, "Cien Años de Soledad", 250.00f, "Cultura"));
    }

    public List<Producto> getTodos() {
        return productos;
    }

    public Optional<Producto> getPorId(Long id) {
        return productos.stream().filter(p -> p.getId().equals(id)).findFirst();
    }

    public Producto crear(ProductoDto dto) {
        Producto nuevo = new Producto(contadorId++, dto.getNombre(), dto.getPrecio(), dto.getCategoria());
        productos.add(nuevo);
        return nuevo;
    }

    public void actualizar(Long id, ProductoDto dto) {
        getPorId(id).ifPresent(p -> {
            p.setNombre(dto.getNombre());
            p.setPrecio(dto.getPrecio());
            p.setCategoria(dto.getCategoria());
        });
    }

    public void eliminar(Long id) {
        productos.removeIf(p -> p.getId().equals(id));
    }
}
