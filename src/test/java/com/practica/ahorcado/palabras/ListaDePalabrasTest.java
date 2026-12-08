package com.practica.ahorcado.palabras;

import static org.assertj.core.api.Assertions.assertThat;

import com.practica.ahorcado.dominio.Letras;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.core.io.ClassPathResource;

class ListaDePalabrasTest {

    @Test
    void laListaDelJuegoSoloTienePalabrasConLetrasDelEspanol() throws IOException {
        List<String> palabras = ListaDePalabras.cargar(new ClassPathResource(ListaDePalabras.ARCHIVO).getInputStream());

        assertThat(palabras).isNotEmpty().doesNotHaveDuplicates();
        assertThat(palabras).allSatisfy(palabra -> assertThat(Letras.esPalabraValida(palabra))
                .as("palabra válida: %s", palabra)
                .isTrue());
    }

    @Test
    void ignoraComentariosYLineasVaciasYPasaAMayusculas() {
        String contenido = "# comentario\n\n  gato \nniño\n";

        List<String> palabras = ListaDePalabras.cargar(new ByteArrayInputStream(contenido.getBytes(StandardCharsets.UTF_8)));

        assertThat(palabras).containsExactly("GATO", "NIÑO");
    }
}
