package controller;

import business.VentaService;

/**
 * VentaController — Controlador del patrón MVC para el proceso de venta.
 *
 *   Vista (View):        GUis.SalaCine
 *   Controlador:          esta clase
 *   Modelo (Model):       business.VentaService (que a su vez usa los
 *                          patrones Builder y Adapter del RA2, y el cliente
 *                          REST hacia ms-ventas del RA4)
 *
 * GUis.SalaCine ya NO construye la boleta ni llama al Adapter de pago
 * directamente: delega toda la operación a este Controller.
 */
public class VentaController {

    private final VentaService service = new VentaService();

    public VentaService.ResultadoVenta confirmarCompra(String peliculaId, String dni, String nombre,
            String pelicula, String sala, String asientos, String tipoTarifa,
            double total, String metodoPago) {
        return service.confirmarVenta(peliculaId, dni, nombre, pelicula, sala, asientos, tipoTarifa, total, metodoPago);
    }
}
