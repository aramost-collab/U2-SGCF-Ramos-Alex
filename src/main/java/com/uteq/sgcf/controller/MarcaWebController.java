package com.uteq.sgcf.controller;

import com.uteq.sgcf.service.MarcaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MarcaWebController {

    private final MarcaService marcaService;

    public MarcaWebController(MarcaService marcaService) {
        this.marcaService = marcaService;
    }

    @GetMapping("/")
    public String inicio() {
        return "redirect:/marcas";
    }

    @GetMapping("/marcas")
    public String listado(Model model) {
        model.addAttribute("marcas", marcaService.listar());
        return "marcas";   // templates/marcas.html
    }
}
