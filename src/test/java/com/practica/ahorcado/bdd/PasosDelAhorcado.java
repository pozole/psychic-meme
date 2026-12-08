package com.practica.ahorcado.bdd;

import static org.assertj.core.api.Assertions.assertThat;

import com.practica.ahorcado.dominio.Letras;
import com.practica.ahorcado.dominio.Partida;
import com.practica.ahorcado.dominio.ServicioDePartidas;
import com.practica.ahorcado.web.EstadoDePartida;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;

/** Pasos de las especificaciones. Juegan a través de la API HTTP del servidor. */
public class PasosDelAhorcado {

    private static final Pattern ENTRE_COMILLAS = Pattern.compile("\"([^\"]*)\"");

    @Autowired
    private SelectorDePalabrasDePrueba selector;

    @Autowired
    private ServicioDePartidas servicio;

    @Value("${local.server.port}")
    private int puerto;

    private RestClient cliente;
    private String palabraSecreta;
    private EstadoDePartida estado;

    @Before
    public void prepararEscenario() {
        selector.reiniciar();
        cliente = RestClient.create("http://localhost:" + puerto);
    }

    // ---- Dado ----

    @Dado("que la palabra secreta es {string}")
    @Dado("que la siguiente palabra secreta es {string}")
    public void queLaPalabraSecretaEs(String palabra) {
        palabraSecreta = Letras.mayusculas(palabra);
        selector.fijar(palabraSecreta);
    }

    @Dado("^que la lista de palabras contiene (.+)$")
    public void queLaListaDePalabrasContiene(String palabras) {
        selector.usarLista(entreComillas(palabras));
    }

    @Dado("que he iniciado una nueva partida")
    @Cuando("inicio una nueva partida")
    public void inicioUnaNuevaPartida() {
        estado = cliente.post().uri("/api/partidas").retrieve().body(EstadoDePartida.class);
    }

    @Dado("que he adivinado {string}")
    @Cuando("adivino {string}")
    public void adivino(String letra) {
        estado = cliente.post()
                .uri("/api/partidas/{id}/intentos", estado.id())
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("letra", letra))
                .retrieve()
                .body(EstadoDePartida.class);
    }

    @Cuando("^adivino ((?:\"[^\"]*\", )*\"[^\"]*\" y \"[^\"]*\")$")
    public void adivinoVariasLetras(String letras) {
        entreComillas(letras).forEach(this::adivino);
    }

    @Cuando("cometo {int} fallos")
    public void cometoFallos(int cantidad) {
        letrasQueNoEstanEnLaPalabra().stream().limit(cantidad).forEach(this::adivino);
    }

    @Dado("que he ganado la partida")
    public void queHeGanadoLaPartida() {
        palabraSecreta.chars()
                .map(c -> Letras.base((char) c))
                .distinct()
                .forEach(c -> adivino(String.valueOf((char) c)));
        assertThat(estado.resultado()).isEqualTo("GANADA");
    }

    @Dado("que he perdido la partida")
    public void queHePerdidoLaPartida() {
        cometoFallos(Partida.MAXIMO_DE_FALLOS);
        assertThat(estado.resultado()).isEqualTo("PERDIDA");
    }

    // ---- Entonces ----

    @Entonces("debería ver la palabra oculta {string}")
    public void deberiaVerLaPalabraOculta(String esperada) {
        assertThat(estado.palabraOculta()).isEqualTo(esperada);
    }

    @Entonces("debería tener {int} intentos restantes")
    public void deberiaTenerIntentosRestantes(int esperados) {
        assertThat(estado.intentosRestantes()).isEqualTo(esperados);
    }

    @Entonces("el dibujo del ahorcado debería mostrar {int} parte(s) del cuerpo")
    public void elDibujoDeberiaMostrarPartes(int esperadas) {
        assertThat(estado.partesDelCuerpo()).isEqualTo(esperadas);
    }

    @Entonces("debería ver el mensaje {string}")
    public void deberiaVerElMensaje(String esperado) {
        assertThat(estado.mensaje()).isEqualTo(esperado);
    }

    @Entonces("no debería ver letras adivinadas")
    public void noDeberiaVerLetrasAdivinadas() {
        assertThat(estado.letrasAdivinadas()).isEmpty();
    }

    @Entonces("debería ver las letras adivinadas {string}")
    public void deberiaVerLasLetrasAdivinadas(String esperadas) {
        assertThat(String.join(", ", estado.letrasAdivinadas())).isEqualTo(esperadas);
    }

    @Entonces("las letras adivinadas no deberían incluir {string}")
    public void lasLetrasAdivinadasNoDeberianIncluir(String letra) {
        assertThat(estado.letrasAdivinadas()).doesNotContain(letra);
    }

    @Entonces("la partida debería haber terminado")
    public void laPartidaDeberiaHaberTerminado() {
        assertThat(estado.terminada()).isTrue();
    }

    @Entonces("^la palabra secreta debería ser una de (.+)$")
    public void laPalabraSecretaDeberiaSerUnaDe(String palabras) {
        assertThat(servicio.obtener(estado.id()).palabraSecreta()).isIn(entreComillas(palabras));
    }

    // ---- Ayudas ----

    private static List<String> entreComillas(String texto) {
        List<String> valores = new ArrayList<>();
        Matcher m = ENTRE_COMILLAS.matcher(texto);
        while (m.find()) {
            valores.add(m.group(1));
        }
        return valores;
    }

    private List<String> letrasQueNoEstanEnLaPalabra() {
        return Letras.ALFABETO.chars()
                .filter(letra -> palabraSecreta.chars().noneMatch(c -> Letras.base((char) c) == letra))
                .mapToObj(letra -> String.valueOf((char) letra))
                .toList();
    }
}
