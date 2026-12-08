package com.practica.ahorcado.dominio;

import java.text.Normalizer;
import java.util.Locale;
import java.util.Optional;

/**
 * Reglas de letras del español: 27 letras (A–Z más Ñ). Las vocales con tilde
 * o diéresis cuentan como su vocal sin tilde; la Ñ es una letra propia.
 */
public final class Letras {

    public static final String ALFABETO = "ABCDEFGHIJKLMNÑOPQRSTUVWXYZ";

    private static final Locale ESPANOL = Locale.of("es");

    private Letras() {
    }

    /** Convierte una entrada del jugador en una letra base válida, si lo es. */
    public static Optional<Character> normalizar(String entrada) {
        if (entrada == null) {
            return Optional.empty();
        }
        String texto = mayusculas(entrada.strip());
        if (texto.codePointCount(0, texto.length()) != 1) {
            return Optional.empty();
        }
        char letra = base(texto.charAt(0));
        return ALFABETO.indexOf(letra) >= 0 ? Optional.of(letra) : Optional.empty();
    }

    /** Devuelve la letra sin tilde ni diéresis. La Ñ se mantiene. */
    public static char base(char letra) {
        return switch (letra) {
            case 'Á' -> 'A';
            case 'É' -> 'E';
            case 'Í' -> 'I';
            case 'Ó' -> 'O';
            case 'Ú', 'Ü' -> 'U';
            default -> letra;
        };
    }

    /** Pasa a mayúsculas y compone los caracteres (p. ej. "N" + tilde → "Ñ"). */
    public static String mayusculas(String texto) {
        return Normalizer.normalize(texto, Normalizer.Form.NFC).toUpperCase(ESPANOL);
    }

    public static boolean esPalabraValida(String palabra) {
        String texto = mayusculas(palabra);
        if (texto.isEmpty()) {
            return false;
        }
        for (char c : texto.toCharArray()) {
            if (ALFABETO.indexOf(base(c)) < 0) {
                return false;
            }
        }
        return true;
    }
}
