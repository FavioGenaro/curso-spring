package com.curso.spring.webapp.springbootweb.controller;

import java.util.Arrays;
// import java.util.ArrayList;
// import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
// import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.curso.spring.webapp.springbootweb.models.User;
import com.curso.spring.webapp.springbootweb.models.dto.UserDto;

// Ahora es un RestController, retorna todo en JSON
@RestController
@RequestMapping("/api") // ruta base para los demás métodos
public class UserRestController {

    // retornamos un Map, al ser un rest, lo convierte a JSON
    // @GetMapping(path = "/details")
    // public Map<String, Object> details() {

    //     Map<String, Object> body = new HashMap<>();

    //     body.put("title", "Hola Mundo Spring Boot");
    //     body.put("name", "Favio");
    //     body.put("lastName", "Hola Mundo Spring Boot");
    //     // body.put("user", user);
    //     return body;
    // }
    
    // ya no retorna un MAP, sino una DTO, estas clases representan los que retornamos en json
    @GetMapping(path="/details")
    public UserDto details() {

        User user = new User("Andres", "Guzman");

        // colocar un usuario y un title
        UserDto userDto = new UserDto();
        userDto.setUser(user);
        userDto.setTitle("Hola Mundo Spring Boot - DTO");

        return userDto;
    }
    
    @GetMapping("/list")
    public List<User> list() {
        User user = new User("Andres", "Guzman");
        User user2 = new User("Pepe", "Doe");
        User user3 = new User("Jhon", "Doe");

        // creamos una lista de usuarios
        List<User> users = Arrays.asList(user, user2, user3); // clase helper Arrays
        // List<User> users = new ArrayList<>();
        // users.add(user);
        // users.add(user2);
        // users.add(user3);

        return users;
    }
    
    @GetMapping(path = "/details-map")
    public Map<String, Object> detailsMap() {

        User user = new User("Andres", "Guzman");
        Map<String, Object> body = new HashMap<>();

        body.put("title", "Hola Mundo Spring Boot");
        body.put("user", user);
        return body;
    }

}
