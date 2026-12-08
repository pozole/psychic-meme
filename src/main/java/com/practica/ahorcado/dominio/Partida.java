package com.practica.ahorcado.dominio;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** Una partida del ahorcado para un jugador. */
public class Partida {

    public static final int MAXIMO_DE_FALLOS = 6;

    private final String id;
    private final String palabraSecreta;
    private final List<Character> letrasAdivinadas = new ArrayList<>();
    private int fallos;
    private String mensaje = "";

    public Partida(String id, String palabraSecreta) {
        if (!Letras.esPalabraValida(palabraSecreta)) {
            throw new IllegalArgumentException("La palabra secreta solo puede tener letras del español: " + palabraSecreta);
        }
        this.id = id;
        this.palabraSecreta = Letras.mayusculas(palabraSecreta);
    }

    public synchronized void adivinar(String entrada) {
        if (terminada()) {
            mensaje = "La partida ha terminado. Inicia una nueva partida para volver a jugar";
            return;
        }
        Optional<Character> posibleLetra = Letras.normalizar(entrada);
        if (posibleLetra.isEmpty()) {
            mensaje = "Por favor, escribe una sola letra";
            return;
        }
        char letra = posibleLetra.get();
        if (letrasAdivinadas.contains(letra)) {
            mensaje = "Ya adivinaste la " + letra;
            return;
        }
        letrasAdivinadas.add(letra);

        if (contiene(letra)) {
            mensaje = ganada() ? "¡Ganaste! La palabra era " + palabraSecreta : "¡Bien hecho!";
        } else {
            fallos++;
            mensaje = perdida()
                    ? "¡Perdiste! La palabra era " + palabraSecreta
                    : "Lo siento, no hay ninguna " + letra;
        }
    }

    private boolean contiene(char letra) {
        return palabraSecreta.chars().anyMatch(c -> Letras.base((char) c) == letra);
    }

    public synchronized String palabraOculta() {
        StringBuilder oculta = new StringBuilder();
        for (char c : palabraSecreta.toCharArray()) {
            if (!oculta.isEmpty()) {
                oculta.append(' ');
            }
            oculta.append(letrasAdivinadas.contains(Letras.base(c)) ? c : '_');
        }
        return oculta.toString();
    }

    public synchronized boolean ganada() {
        return palabraSecreta.chars().allMatch(c -> letrasAdivinadas.contains(Letras.base((char) c)));
    }

    public synchronized boolean perdida() {
        return fallos >= MAXIMO_DE_FALLOS;
    }

    public synchronized boolean terminada() {
        return ganada() || perdida();
    }

    public synchronized int intentosRestantes() {
        return MAXIMO_DE_FALLOS - fallos;
    }

    public synchronized int fallos() {
        return fallos;
    }

    public synchronized List<Character> letrasAdivinadas() {
        return List.copyOf(letrasAdivinadas);
    }

    public synchronized String mensaje() {
        return mensaje;
    }

    public String id() {
        return id;
    }

    public String palabraSecreta() {
        return palabraSecreta;
    }
}
