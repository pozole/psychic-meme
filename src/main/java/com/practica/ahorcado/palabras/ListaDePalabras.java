package com.practica.ahorcado.palabras;

import com.practica.ahorcado.dominio.Letras;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

/** Lee la lista de palabras: una por línea; se ignoran líneas vacías y las que empiezan con #. */
public final class ListaDePalabras {

    public static final String ARCHIVO = "palabras.txt";

    private ListaDePalabras() {
    }

    public static List<String> cargar(InputStream entrada) {
        try (entrada) {
            String contenido = new String(entrada.readAllBytes(), StandardCharsets.UTF_8);
            return contenido.lines()
                    .map(String::strip)
                    .filter(linea -> !linea.isEmpty() && !linea.startsWith("#"))
                    .map(Letras::mayusculas)
                    .toList();
        } catch (IOException e) {
            throw new UncheckedIOException("No se pudo leer la lista de palabras", e);
        }
    }
}
