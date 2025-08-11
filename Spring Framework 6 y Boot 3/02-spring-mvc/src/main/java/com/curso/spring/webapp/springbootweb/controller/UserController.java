package com.curso.spring.webapp.springbootweb.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.curso.spring.webapp.springbootweb.models.User;

// Componente controller de spring, es un bean
@Controller
public class UserController {

  // @GetMapping("/details")
  // // Inyectamos el model, este siempre es recibido de forma automatica por spring
  // // el model se usa para vistas
  // public String details(Model model) {
  //   // Creamos atributos
  //   model.addAttribute("title", "hola mundo");
  //   model.addAttribute("name", "Favio");
  //   model.addAttribute("lastname", "Saico");

  //   return "details"; // retornamos el nombre del template, así debe estar creado en resourses

  // }

  @GetMapping("/details")
  public String details(Model model) {

      User user = new User("Andres", "Guzman");
      // user.setEmail("andres@correo.com");
      model.addAttribute("title", "Hola Mundo Spring Boot");
      model.addAttribute("user", user);
      return "details";
  }

  @GetMapping("/list")
  public String list(ModelMap model) {
    model.addAttribute("title", "Listado de usuarios!");

    // List<User> users = Arrays.asList(
    //   new User("Pepa", "Gonzalez"),
    //   new User("Lalo", "Perez", "lalo@correo.com"),
    //   new User("Juanita", "Roe", "juana@correo.com"),
    //   new User("Andres", "Doe")
    // );

    // model.addAttribute("users", users);
    return "list";
  }
    
  // Retorna la lista,este es un método que retorna una variable users de forma global al controlador
  @ModelAttribute("users")
  public List<User> usersModel() {
    return Arrays.asList(
      new User("Pepa", "Gonzalez"),
      new User("Lalo", "Perez", "lalo@correo.com"),
      new User("Juanita", "Roe", "juana@correo.com"),
      new User("Andres", "Doe")
    );
  }

}
