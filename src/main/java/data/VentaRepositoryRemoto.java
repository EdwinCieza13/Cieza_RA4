package data;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Map;

/**
 * VentaRepositoryRemoto — cliente REST que registra la venta confirmada en
 * el monolito de escritorio también en el microservicio ms-ventas
 * (http://localhost:8082), el cual a su vez valida la película contra
 * ms-cartelera. Uso best-effort: si los microservicios no están corriendo,
 * la venta local (ya construida con el Builder de RA2) igual se completa;
 * solo se informa en el panel de notificaciones que no hubo sincronización.
 */
public class VentaRepositoryRemoto {

    private static final String BASE_URL = "http://localhost:8082/api/ventas";
    private final HttpClient client = HttpClient.newBuilder()
        .connectTimeout(Duration.ofSeconds(3))
        .build();

    public static class ResultadoRemoto {
        public final boolean exito;
        public final String mensaje;
        public ResultadoRemoto(boolean exito, String mensaje) { this.exito = exito; this.mensaje = mensaje; }
    }

    public ResultadoRemoto registrar(String peliculaId, String dni, String nombre,
                                      String asientos, double total, String metodoPago) {
        try {
            Map<String, Object> body = Map.of(
                "peliculaId", peliculaId,
                "dniCliente", dni,
                "nombreCliente", nombre,
                "asientos", asientos,
                "total", total,
                "metodoPago", metodoPago
            );
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .timeout(Duration.ofSeconds(3))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(JsonUtil.escribir(body)))
                .build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 201) {
                Map<String, String> creada = JsonUtil.leerObjetoPlano(response.body());
                return new ResultadoRemoto(true, "Venta sincronizada con ms-ventas (id " + creada.get("id") + ")");
            }
            return new ResultadoRemoto(false, "ms-ventas respondió " + response.statusCode() + ": " + response.body());
        } catch (Exception e) {
            return new ResultadoRemoto(false, "ms-ventas no disponible en el puerto 8082 (" + e.getMessage() + ")");
        }
    }
}
