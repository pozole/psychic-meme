package com.practica.ahorcado.web;

import com.practica.ahorcado.dominio.ServicioDePartidas;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/partidas")
public class ControladorDePartidas {

    private final ServicioDePartidas servicio;

    public ControladorDePartidas(ServicioDePartidas servicio) {
        this.servicio = servicio;
    }

    @PostMapping
    public EstadoDePartida crear() {
        return EstadoDePartida.de(servicio.crear());
    }

    @GetMapping("/{id}")
    public EstadoDePartida obtener(@PathVariable String id) {
        return EstadoDePartida.de(servicio.obtener(id));
    }

    @PostMapping("/{id}/intentos")
    public EstadoDePartida adivinar(@PathVariable String id, @RequestBody SolicitudDeIntento solicitud) {
        return EstadoDePartida.de(servicio.adivinar(id, solicitud.letra()));
    }

    public record SolicitudDeIntento(String letra) {
    }
}
