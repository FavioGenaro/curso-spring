package com.curso.spring.webapp.springbootweb.controller;

import java.util.HashMap;
import java.util.List;
// import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.beans.factory.annotation.Value;
// import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.curso.spring.webapp.springbootweb.models.User;
import com.curso.spring.webapp.springbootweb.models.dto.ParamDto;


@RestController
@RequestMapping("/api/var")
public class PathVariableController {

    // leemos los valores del archivo application.properties
    @Value("${config.username}")
    private String username;

    @Value("${config.listOfValues}")
    private List<String> listOfValues; // puede ser un String[], se convier automaticamente por las comas
    
    @Value("${config.code}")
    private Integer code;
    
    // usamos un lenguaje de expresiones de spring
    @Value("#{'${config.listOfValues}'.toUpperCase().split(',')}")
    private List<String> valueList;

    @Value("#{'${config.listOfValues}'.toUpperCase()}")
    private String valueString;

    // Obtenemos un objeto desde las properties
    @Value("#{${config.valuesMap}}")
    private Map<String, Object> valuesMap;

    // obtenenemos la propiedad de un objeto
    @Value("#{${config.valuesMap}.product}")
    private String product;
    
    @Value("#{${config.valuesMap}.price}")
    private Long price;

    // @Autowired es una forma de inyección
    // otra forma de acceder a los .properties
    @Autowired
    private Environment environment;
    
    // {message} es una ruta variable, es requerido por defecto
    @GetMapping("/baz/{message}")
    // puede recibir un nombre, pero debe ser igual al del @GetMapping
    public ParamDto baz(@PathVariable String message) {

        ParamDto param = new ParamDto();
        param.setMessage(message);
        return param;
    }
    
    // multiples paths variables
    @GetMapping("/mix/{product}/{id}")
    public Map<String, Object> mixPathVar(@PathVariable String product, @PathVariable Long id) {
        // retornamos en un map
        Map<String, Object> json = new HashMap<>();
        json.put("product", product);
        json.put("id", id);

        return json;
    }
    
    // metodo post
    @PostMapping("/create")
    public User create(@RequestBody User user) {
        // solo cambiamos el nombre a mayuscula
        // hacer algo con el usuario save en la bbdd
        user.setName(user.getName().toUpperCase());
        return user;
    }

    @GetMapping("/values")
    // podemos usar @Value inyectandolo al método
    public Map<String, Object> values(@Value("${config.message}") String message) {
        
        Map<String, Object> json = new HashMap<>();
        json.put("username", username);
        json.put("code", code);
        json.put("message", message);
        
        json.put("listOfValues", listOfValues);
        json.put("valueString", valueString);
        json.put("valueList", valueList);
        
        // Objeto desde value.properties
        json.put("valueMap", valuesMap);
        json.put("product", product);
        json.put("price", price);
        
        // se toma el valor y se convier a un tipo Long
        Long code2 = environment.getProperty("config.code", Long.class);
        // Desde Environment
        json.put("messageEnvironment", environment.getProperty("config.message"));
        json.put("codeEnvironment", code2);

        return json;
    }
}
