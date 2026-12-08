package com.practica.ahorcado.palabras;

import java.io.IOException;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

@Configuration
public class ConfiguracionDePalabras {

    @Bean
    public SelectorDePalabras selectorDePalabras() throws IOException {
        var palabras = ListaDePalabras.cargar(new ClassPathResource(ListaDePalabras.ARCHIVO).getInputStream());
        return new SelectorAleatorio(palabras);
    }
}
