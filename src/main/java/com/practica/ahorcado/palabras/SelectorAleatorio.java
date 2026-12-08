package com.practica.ahorcado.palabras;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/** Elige una palabra al azar de una lista. */
public class SelectorAleatorio implements SelectorDePalabras {

    private final List<String> palabras;

    public SelectorAleatorio(List<String> palabras) {
        if (palabras.isEmpty()) {
            throw new IllegalArgumentException("La lista de palabras está vacía");
        }
        this.palabras = List.copyOf(palabras);
    }

    @Override
    public String elegir() {
        return palabras.get(ThreadLocalRandom.current().nextInt(palabras.size()));
    }
}
