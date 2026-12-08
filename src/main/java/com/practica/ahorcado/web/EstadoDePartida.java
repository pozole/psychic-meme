package com.practica.ahorcado.web;

import com.practica.ahorcado.dominio.Partida;
import java.util.List;

/**
 * Lo que ve el jugador. La palabra secreta solo se incluye cuando la partida termina.
 *
 * @param resultado EN_CURSO, GANADA o PERDIDA
 */
public record EstadoDePartida(
        String id,
        String palabraOculta,
        int intentosRestantes,
        int partesDelCuerpo,
        List<String> letrasAdivinadas,
        String mensaje,
        boolean terminada,
        String resultado,
        String palabraSecreta) {

    public static EstadoDePartida de(Partida partida) {
        String resultado = partida.ganada() ? "GANADA" : partida.perdida() ? "PERDIDA" : "EN_CURSO";
        return new EstadoDePartida(
                partida.id(),
                partida.palabraOculta(),
                partida.intentosRestantes(),
                partida.fallos(),
                partida.letrasAdivinadas().stream().map(String::valueOf).toList(),
                partida.mensaje(),
                partida.terminada(),
                resultado,
                partida.terminada() ? partida.palabraSecreta() : null);
    }
}
