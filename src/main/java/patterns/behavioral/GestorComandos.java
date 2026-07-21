package patterns.behavioral;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * GestorComandos — Invoker del patrón Command. Mantiene el historial de
 * comandos ejecutados para poder deshacer/rehacer. Ver Comando.java para
 * la explicación completa del patrón.
 */
public class GestorComandos {
    private final Deque<Comando> pilaDeshacer = new ArrayDeque<>();
    private final Deque<Comando> pilaRehacer  = new ArrayDeque<>();

    /** Ejecuta un comando nuevo y lo registra en el historial. */
    public void ejecutar(Comando cmd) {
        cmd.ejecutar();
        pilaDeshacer.push(cmd);
        pilaRehacer.clear(); // toda acción nueva invalida el historial de "rehacer"
        System.out.println("[Command] Ejecutado: " + cmd.getDescripcion());
    }

    public boolean deshacer() {
        if (pilaDeshacer.isEmpty()) return false;
        Comando cmd = pilaDeshacer.pop();
        cmd.deshacer();
        pilaRehacer.push(cmd);
        System.out.println("[Command] Deshecho: " + cmd.getDescripcion());
        return true;
    }

    public boolean rehacer() {
        if (pilaRehacer.isEmpty()) return false;
        Comando cmd = pilaRehacer.pop();
        cmd.ejecutar();
        pilaDeshacer.push(cmd);
        System.out.println("[Command] Rehecho: " + cmd.getDescripcion());
        return true;
    }

    public boolean hayDeshacer() { return !pilaDeshacer.isEmpty(); }
    public boolean hayRehacer()  { return !pilaRehacer.isEmpty(); }

    public void limpiarHistorial() {
        pilaDeshacer.clear();
        pilaRehacer.clear();
    }
}
