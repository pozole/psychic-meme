package com.practica.ahorcado.bdd;

import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;

/** Levanta el servidor web en un puerto aleatorio para cada ejecución de las especificaciones. */
@CucumberContextConfiguration
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Import(ConfiguracionCucumber.Palabras.class)
public class ConfiguracionCucumber {

    @TestConfiguration
    static class Palabras {

        @Bean
        @Primary
        SelectorDePalabrasDePrueba selectorDePalabrasDePrueba() {
            return new SelectorDePalabrasDePrueba();
        }
    }
}
