package com.upiiz.tienda.controllers;

import com.upiiz.tienda.dto.CategoriaDto;
import com.upiiz.tienda.models.Categoria;
import com.upiiz.tienda.services.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("categorias", categoriaService.getTodas());
        return "listado-categorias";
    }

    @GetMapping("/nueva")
    public String formularioCrear(Model model) {
        model.addAttribute("categoria", new CategoriaDto());
        return "formulario-agregar-categoria";
    }

    @PostMapping
    public String guardar(@ModelAttribute CategoriaDto categoriaDto) {
        categoriaService.crear(categoriaDto);
        return "redirect:/categorias";
    }

    @GetMapping("/actualizar/{id}")
    public String formularioActualizar(@PathVariable Long id, Model model) {
        Optional<Categoria> categoria = categoriaService.getPorId(id);
        categoria.ifPresent(value -> model.addAttribute("categoria", value));
        return "formulario-actualizar-categoria";
    }

    @PostMapping("/actualizar")
    public String actualizar(@ModelAttribute Categoria categoria) {
        CategoriaDto dto = new CategoriaDto(categoria.getNombre(), categoria.getDescripcion());
        categoriaService.actualizar(categoria.getId(), dto);
        return "redirect:/categorias";
    }

    // Confirmacion y Eliminacion
    @GetMapping("/eliminar/confirmar/{id}")
    public String confirmarEliminar(@PathVariable Long id, Model model) {
        categoriaService.getPorId(id).ifPresent(c -> model.addAttribute("categoria", c));
        return "formulario-eliminar-categoria";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        categoriaService.eliminar(id);
        return "redirect:/categorias";
    }
}