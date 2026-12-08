package com.practica.ahorcado.dominio;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class PartidaNoEncontrada extends RuntimeException {

    public PartidaNoEncontrada(String id) {
        super("No existe la partida " + id);
    }
}
