package com.curso.spring.webapp.springbootweb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    
    // para cualquiera de las rutas
    @GetMapping({"", "/", "/home"})
    public String home() {
        // retorna esa vista list cambiando la url y sirviendo list
        return "redirect:/list";

        // No cambia la url, pero sirve list en la misma url ingresada
        // return "forward:/list";
    }
}
