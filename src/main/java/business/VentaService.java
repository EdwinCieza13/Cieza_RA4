package business;

import data.VentaRepositoryRemoto;
import patterns.creational.BoletaDirector;
import patterns.creational.BoletaProducto;
import patterns.structural.AdapterPagoFactory;
import patterns.structural.IProcesadorPago;

/**
 * VentaService — capa de lógica de negocio del proceso de venta. Orquesta:
 *   1) el Builder (BoletaDirector, RA2) para construir la boleta local,
 *   2) el Adapter de pago (IProcesadorPago, RA2) para procesar el cobro,
 *   3) el cliente REST (VentaRepositoryRemoto) para sincronizar la venta
 *      con el microservicio ms-ventas (arquitectura de microservicios, RA4).
 *
 * Esta clase es el punto donde conviven, en una sola operación de negocio,
 * la arquitectura en capas, el patrón MVC (es invocada por VentaController)
 * y la arquitectura de microservicios.
 */
public class VentaService {

    private final VentaRepositoryRemoto ventaRemota = new VentaRepositoryRemoto();

    public static class ResultadoVenta {
        public final BoletaProducto boleta;
        public final IProcesadorPago procesador;
        public final boolean pagoOk;
        public final String mensajeSincronizacion;

        public ResultadoVenta(BoletaProducto boleta, IProcesadorPago procesador, boolean pagoOk, String mensajeSincronizacion) {
            this.boleta = boleta;
            this.procesador = procesador;
            this.pagoOk = pagoOk;
            this.mensajeSincronizacion = mensajeSincronizacion;
        }
    }

    public ResultadoVenta confirmarVenta(String peliculaId, String dni, String nombre, String pelicula,
                                          String sala, String asientos, String tipoTarifa,
                                          double total, String metodoPago) {
        // 1) Adapter de pago (RA2)
        IProcesadorPago procesador = AdapterPagoFactory.obtener(metodoPago, dni);
        boolean pagoOk = procesador.procesarPago(total, "VENTA-" + System.currentTimeMillis());
        if (!pagoOk) {
            return new ResultadoVenta(null, procesador, false, null);
        }

        // 2) Builder (RA2) — boleta local
        BoletaDirector director = new BoletaDirector();
        BoletaProducto boleta = director.construir(dni, nombre, pelicula, sala, asientos, tipoTarifa, total, metodoPago);

        // 3) Sincronización con el microservicio ms-ventas (RA4 — best-effort)
        VentaRepositoryRemoto.ResultadoRemoto remoto =
            ventaRemota.registrar(peliculaId, dni, nombre, asientos, total, metodoPago);

        return new ResultadoVenta(boleta, procesador, true, remoto.mensaje);
    }
}
