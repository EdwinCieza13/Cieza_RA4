package patterns.behavioral;

/**
 * PATRÓN OBSERVER — Notificación de cambios del carrito de compra
 *
 * Subject:          CarritoCompra (ConcreteSubject, implementa SujetoVenta)
 * Observer:         ObservadorVenta (esta interfaz)
 * ConcreteObserver: cualquier componente de la GUI que se suscriba
 *                    (ej. GUis.SalaCine.PanelResumenObserver,
 *                         GUis.SalaCine.PanelNotificacionesObserver)
 *
 * Cada vez que se agrega/quita una butaca (desde un Comando), CarritoCompra
 * notifica automáticamente a todos los observadores suscritos, quienes
 * refrescan su parte de la interfaz (total a pagar, cantidad de asientos, etc).
 */
public interface ObservadorVenta {
    void actualizar(CarritoCompra carrito);
}
