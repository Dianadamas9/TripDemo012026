package com.claseafe.proymvc01.controller;

import java.util.LinkedList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.claseafe.proymvc01.model.Categoria;

@Controller
@RequestMapping("/categorias")
public class CategoriasTripController {

    private List<Categoria> lista = new LinkedList<>();

    @GetMapping("/index")
    public String mostrarLista(Model model) {
        model.addAttribute("categorias", lista);
        return "categorias/listCategoria";
    }

    @GetMapping("/create")
    public String crearCategoria(Model model) {
        model.addAttribute("categoria", new Categoria());
        return "categorias/formCategoria";
    }

    @PostMapping("/save")
    public String guardarCategoria(Categoria categoria) {

        categoria.setId(lista.size() + 1);
        lista.add(categoria);

        return "redirect:/categorias/index";
    }
    
    @GetMapping("/delete")
    public String eliminarCategoria(@RequestParam("id") int id) {
        lista.removeIf(c -> c.getId() == id);
        return "redirect:/categorias/index";
    }
}