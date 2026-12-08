package com.practica.ahorcado.bdd;

import com.practica.ahorcado.palabras.SelectorAleatorio;
import com.practica.ahorcado.palabras.SelectorDePalabras;
import java.util.List;

/** Permite que cada escenario decida la palabra secreta o la lista de palabras. */
public class SelectorDePalabrasDePrueba implements SelectorDePalabras {

    private volatile SelectorDePalabras actual;

    public void fijar(String palabra) {
        actual = () -> palabra;
    }

    public void usarLista(List<String> palabras) {
        actual = new SelectorAleatorio(palabras);
    }

    public void reiniciar() {
        actual = null;
    }

    @Override
    public String elegir() {
        if (actual == null) {
            throw new IllegalStateException("El escenario no indicó la palabra secreta ni la lista de palabras");
        }
        return actual.elegir();
    }
}
