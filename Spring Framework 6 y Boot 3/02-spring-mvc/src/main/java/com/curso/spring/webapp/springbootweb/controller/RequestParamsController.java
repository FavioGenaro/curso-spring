package com.curso.spring.webapp.springbootweb.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.curso.spring.webapp.springbootweb.models.dto.ParamDto;
import com.curso.spring.webapp.springbootweb.models.dto.ParamMixDto;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/params")
public class RequestParamsController {
    
    @GetMapping("/foo")
    // usamos @RequestParam para recibir un parámetro llamado message
    public ParamDto foo(@RequestParam(required = false, defaultValue = "Hola que tal") String message) {

        ParamDto param = new ParamDto();
        param.setMessage(message);
        return param;
    }
    
    @GetMapping("/bar")
    // recibe dos parámetros en la url, no tienen configuraciones asi que por defecto son obligatorios
    public ParamMixDto bar(@RequestParam String text, @RequestParam Integer code) {

        ParamMixDto params = new ParamMixDto();
        params.setMessage(text);
        params.setCode(code);
        return params;
    }
    
    @GetMapping("/request")
    // HttpServletRequest es un objeto nativo de Java para extraer todos los datos de la petición
    public ParamMixDto request(HttpServletRequest request) {

        Integer code = 10;

        try {
            // obtenemos el parámetro code
            code = Integer.parseInt(request.getParameter("code"));
        } catch (NumberFormatException e) {
            // con hace nada, así que el código continua
        }

        ParamMixDto params = new ParamMixDto();
        params.setCode(code);
        // obtenemos el paramétro message
        params.setMessage(request.getParameter("message"));

        return params;
    }
}
