package patterns.structural;

/**
 * PATRÓN ADAPTER — Integración de Métodos de Pago
 *
 * Uso desde la GUI (ej. SalaCine o CarteleraPeliculas):
 *   IProcesadorPago pago = AdapterPagoFactory.obtener("YAPE", "987654321");
 *   boolean ok = pago.procesarPago(monto, referencia);
 *   JOptionPane.showMessageDialog(this, pago.getRecibo(monto, referencia));
 */

// ── Target ────────────────────────────────────────────────────────────────────
public interface IProcesadorPago {
    boolean procesarPago(double monto, String referencia);
    String  obtenerEstado(String referencia);
    String  getNombreMetodo();
    String  getRecibo(double monto, String referencia);
}

// ── Adaptee 1: Sistema legacy de caja ────────────────────────────────────────
class CajaEfectivoLegacy {
    public boolean registrarCobro(double importe) {
        System.out.println("[Efectivo Legacy] Cobro registrado: S/" + String.format("%.2f", importe));
        return true;
    }
    public String consultarCierre() { return "CAJA_ABIERTA"; }
}

// ── Adaptee 2: API de Yape ────────────────────────────────────────────────────
class YapeAPI {
    public String solicitarPago(String celular, double monto) {
        System.out.println("[Yape] Solicitud a " + celular + " por S/" + monto);
        return "YAPE-" + System.currentTimeMillis();
    }
    public boolean confirmarTransaccion(String txnId) {
        System.out.println("[Yape] Transacción confirmada: " + txnId);
        return true;
    }
}

// ── Adaptee 3: Terminal de tarjeta ────────────────────────────────────────────
class TerminalTarjeta {
    public int procesarTarjeta(String numeroMascarado, double monto) {
        System.out.println("[Tarjeta] Procesando cargo de S/" + monto);
        return (int)(Math.random() * 900000) + 100000;
    }
    public String obtenerVoucher(int codAuth) { return "VOUCHER-" + codAuth; }
}

// ── Adapter 1: Efectivo ───────────────────────────────────────────────────────
class EfectivoAdapter implements IProcesadorPago {
    private CajaEfectivoLegacy caja = new CajaEfectivoLegacy();
    @Override public boolean procesarPago(double monto, String ref) { return caja.registrarCobro(monto); }
    @Override public String  obtenerEstado(String ref)              { return caja.consultarCierre(); }
    @Override public String  getNombreMetodo()                      { return "EFECTIVO"; }
    @Override public String  getRecibo(double monto, String ref) {
        return "Pago en efectivo | S/" + String.format("%.2f", monto) + " | Ref: " + ref;
    }
}

// ── Adapter 2: Yape ───────────────────────────────────────────────────────────
class YapeAdapter implements IProcesadorPago {
    private YapeAPI api = new YapeAPI();
    private String celular;
    private String ultimaTxn;
    public YapeAdapter(String celular) { this.celular = celular; }
    @Override public boolean procesarPago(double monto, String ref) {
        ultimaTxn = api.solicitarPago(celular, monto);
        return api.confirmarTransaccion(ultimaTxn);
    }
    @Override public String obtenerEstado(String ref) {
        return ultimaTxn != null ? "YAPE_OK: " + ultimaTxn : "PENDIENTE";
    }
    @Override public String getNombreMetodo() { return "YAPE"; }
    @Override public String getRecibo(double monto, String ref) {
        return "Pago Yape (" + celular + ") | S/" + String.format("%.2f", monto) + " | TXN: " + ultimaTxn;
    }
}

// ── Adapter 3: Tarjeta ────────────────────────────────────────────────────────
class TarjetaAdapter implements IProcesadorPago {
    private TerminalTarjeta terminal = new TerminalTarjeta();
    private int codAuth;
    @Override public boolean procesarPago(double monto, String ref) {
        codAuth = terminal.procesarTarjeta("****", monto); return codAuth > 0;
    }
    @Override public String obtenerEstado(String ref) {
        return codAuth > 0 ? "APROBADO: " + codAuth : "RECHAZADO";
    }
    @Override public String getNombreMetodo() { return "TARJETA"; }
    @Override public String getRecibo(double monto, String ref) {
        return "Pago Tarjeta | S/" + String.format("%.2f", monto) + " | Auth: " + terminal.obtenerVoucher(codAuth);
    }
}


