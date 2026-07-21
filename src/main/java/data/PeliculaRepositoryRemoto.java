package data;

import model.Pelicula;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * PeliculaRepositoryRemoto — implementación concreta del Repository que
 * consume el microservicio REST ms-cartelera (http://localhost:8081),
 * en lugar de la lista en memoria del monolito. Es la pieza que conecta la
 * arquitectura en capas del cliente de escritorio con la arquitectura de
 * microservicios.
 */
public class PeliculaRepositoryRemoto implements PeliculaRepository {

    private static final String BASE_URL = "http://localhost:8081/api/peliculas";
    private final HttpClient client = HttpClient.newBuilder()
        .connectTimeout(Duration.ofSeconds(3))
        .build();

    @Override
    public List<Pelicula> listarTodas() {
        List<Pelicula> resultado = new ArrayList<>();
        try {
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .timeout(Duration.ofSeconds(3))
                .GET().build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 200) {
                for (Map<String, String> obj : JsonUtil.leerArregloDeObjetos(response.body())) {
                    resultado.add(new Pelicula(
                        obj.getOrDefault("titulo", ""),
                        obj.getOrDefault("genero", ""),
                        obj.getOrDefault("duracion", "0")
                    ));
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("No se pudo contactar a ms-cartelera (puerto 8081): " + e.getMessage(), e);
        }
        return resultado;
    }

    @Override
    public void agregar(Pelicula p) {
        try {
            Map<String, Object> body = Map.of(
                "titulo", p.getTitulo(),
                "genero", p.getGenero(),
                "duracion", p.getDuracion(),
                "formato", "2D",
                "idioma", "Español"
            );
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .timeout(Duration.ofSeconds(3))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(JsonUtil.escribir(body)))
                .build();
            client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (Exception e) {
            throw new RuntimeException("No se pudo registrar la película en ms-cartelera: " + e.getMessage(), e);
        }
    }
}
