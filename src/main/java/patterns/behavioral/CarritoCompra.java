package patterns.behavioral;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Subject (interfaz) del patrón Observer. No necesita ser público: los
 * consumidores externos (GUis) solo interactúan con CarritoCompra, que ya
 * expone sus métodos como públicos.
 */
interface SujetoVenta {
    void agregarObservador(ObservadorVenta obs);
    void quitarObservador(ObservadorVenta obs);
    void notificarObservadores();
}

/**
 * CarritoCompra — ConcreteSubject. Mantiene el conjunto de butacas
 * seleccionadas y notifica a los observadores ante cualquier cambio.
 * Ver ObservadorVenta.java para la explicación completa del patrón.
 */
public class CarritoCompra implements SujetoVenta {

    private final Set<ButacaContext> butacasSeleccionadas = new LinkedHashSet<>();
    private final List<ObservadorVenta> observadores = new ArrayList<>();
    private double precioBase = 15.0; // precio base por entrada (igual a CineConfiguracion.precioGeneral)

    @Override public void agregarObservador(ObservadorVenta obs) { observadores.add(obs); }
    @Override public void quitarObservador(ObservadorVenta obs)  { observadores.remove(obs); }

    @Override public void notificarObservadores() {
        for (ObservadorVenta obs : observadores) {
            obs.actualizar(this);
        }
    }

    public void agregarButaca(ButacaContext butaca) {
        butacasSeleccionadas.add(butaca);
        notificarObservadores();
    }

    public void quitarButaca(ButacaContext butaca) {
        butacasSeleccionadas.remove(butaca);
        notificarObservadores();
    }

    public void vaciar() {
        butacasSeleccionadas.clear();
        notificarObservadores();
    }

    public Set<ButacaContext> getButacas()   { return butacasSeleccionadas; }
    public int getCantidad()                 { return butacasSeleccionadas.size(); }
    public double getPrecioBase()            { return precioBase; }
    public void setPrecioBase(double precio) { this.precioBase = precio; notificarObservadores(); }

    public String getCodigosAsientos() {
        StringBuilder sb = new StringBuilder();
        for (ButacaContext b : butacasSeleccionadas) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(b.getCodigo());
        }
        return sb.toString();
    }
}
