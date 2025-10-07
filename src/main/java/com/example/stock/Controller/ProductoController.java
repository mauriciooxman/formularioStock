package com.example.stock.Controller;

import com.example.stock.Model.Producto;
import com.example.stock.Service.ProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    // LISTAR TODOS LOS PRODUCTOS
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("productos", productoService.findAll());
        return "productos/lista";
    }

    // MOSTRAR FORMULARIO NUEVO PRODUCTO
    @GetMapping("/form")
    public String nuevoProducto(Model model) {
        model.addAttribute("producto", new Producto());
        return "productos/form";
    }

    // GUARDAR PRODUCTO (nuevo o editado)
    @PostMapping
    public String guardar(@ModelAttribute Producto producto) {
        productoService.save(producto);
        return "redirect:/productos";
    }

    // EDITAR PRODUCTO EXISTENTE
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("producto", productoService.findById(id));
        return "productos/form";
    }

    // ELIMINAR PRODUCTO
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        productoService.delete(id);
        return "redirect:/productos";
    }
}

