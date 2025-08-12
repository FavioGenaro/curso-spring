package com.curso.spring.webapp.springbootweb;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;

// de ser @Configuration para que se tomen esto valores
@Configuration
@PropertySources({
        // agregamos la configuración de encoding = "UTF-8" para permitir tilde y ñ
        @PropertySource(value="classpath:values.properties", encoding = "UTF-8"),
})
public class ValuesConfig {

}
