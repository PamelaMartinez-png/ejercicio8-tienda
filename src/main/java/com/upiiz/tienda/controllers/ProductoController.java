package com.upiiz.tienda.controllers;

import com.upiiz.tienda.dto.ProductoDto;
import com.upiiz.tienda.models.Producto;
import com.upiiz.tienda.services.CategoriaService;
import com.upiiz.tienda.services.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/productos")
public class ProductoController {
    //caja de opciones de categoria
    @Autowired
    private CategoriaService categoriaService;

    @Autowired
    private ProductoService productoService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("productos", productoService.getTodos());
        return "listado-productos";
    }

    @GetMapping("/nuevo")
    public String formularioCrear(Model model) {
        model.addAttribute("producto", new ProductoDto());
        model.addAttribute("categorias", categoriaService.getTodas());

        return "formulario-agregar-producto";
    }

    @PostMapping
    public String guardar(@ModelAttribute ProductoDto productoDto) {
        productoService.crear(productoDto);
        return "redirect:/productos";
    }

    @GetMapping("/actualizar/{id}")
    public String formularioActualizar(@PathVariable Long id, Model model) {
        productoService.getPorId(id).ifPresent(p -> model.addAttribute("producto", p));
        model.addAttribute("categorias", categoriaService.getTodas());
        return "formulario-actualizar-producto";
    }

    @PostMapping("/actualizar")
    public String actualizar(@ModelAttribute Producto producto) {
        ProductoDto dto = new ProductoDto(producto.getNombre(), producto.getPrecio(), producto.getCategoria());
        productoService.actualizar(producto.getId(), dto);
        return "redirect:/productos";
    }

    // Confirmacion y Eliminacion
    @GetMapping("/eliminar/confirmar/{id}")
    public String confirmarEliminar(@PathVariable Long id, Model model) {
        productoService.getPorId(id).ifPresent(p -> model.addAttribute("producto", p));
        return "formulario-eliminar-producto";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        productoService.eliminar(id);
        return "redirect:/productos";
    }

}