package com.practica.ahorcado.dominio;

import com.practica.ahorcado.palabras.SelectorDePalabras;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;

/** Crea partidas y las guarda en memoria. */
@Service
public class ServicioDePartidas {

    private final SelectorDePalabras selectorDePalabras;
    private final Map<String, Partida> partidas = new ConcurrentHashMap<>();

    public ServicioDePartidas(SelectorDePalabras selectorDePalabras) {
        this.selectorDePalabras = selectorDePalabras;
    }

    public Partida crear() {
        Partida partida = new Partida(UUID.randomUUID().toString(), selectorDePalabras.elegir());
        partidas.put(partida.id(), partida);
        return partida;
    }

    public Partida obtener(String id) {
        Partida partida = partidas.get(id);
        if (partida == null) {
            throw new PartidaNoEncontrada(id);
        }
        return partida;
    }

    public Partida adivinar(String id, String letra) {
        Partida partida = obtener(id);
        partida.adivinar(letra);
        return partida;
    }
}
