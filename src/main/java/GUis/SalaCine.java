package GUis;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

import patterns.behavioral.*;
import patterns.creational.BoletaDirector;
import patterns.creational.BoletaProducto;
import patterns.structural.AdapterPagoFactory;
import patterns.structural.IProcesadorPago;
import controller.VentaController;
import business.VentaService;

/**
 * SalaCine — Módulo interactivo de venta de entradas (RA3).
 *
 * Integra los 4 patrones de comportamiento sobre el flujo real de venta:
 *
 *  · STATE    -> cada butaca (ButacaContext) es una máquina de estados
 *                LIBRE / SELECCIONADA / OCUPADA que decide su propio color
 *                y qué transiciones son válidas.
 *  · COMMAND  -> cada click sobre una butaca se encapsula como un Comando
 *                (ComandoSeleccionarButaca / ComandoDeseleccionarButaca)
 *                gestionado por un GestorComandos (Invoker) con Undo/Redo.
 *  · OBSERVER -> el CarritoCompra (Subject) notifica automáticamente a los
 *                paneles de Resumen y de Notificaciones (Observers) cada
 *                vez que cambia la selección de butacas.
 *  · STRATEGY -> el total a pagar se calcula con la tarifa elegida en el
 *                combo (Normal / Estudiante / Promoción 3x2 / VIP), cada
 *                una un algoritmo intercambiable en tiempo de ejecución.
 *
 * Al confirmar la compra se reutiliza el Builder (BoletaDirector) y el
 * Adapter de pagos (IProcesadorPago) ya implementados en RA2, cerrando el
 * flujo completo: STATE + COMMAND + OBSERVER + STRATEGY + BUILDER + ADAPTER.
 */
public class SalaCine extends javax.swing.JFrame {

    // ── Colaboradores de los patrones de comportamiento ─────────────────────
    private final CarritoCompra carrito         = new CarritoCompra();
    private final ContextoTarifa contextoTarifa = new ContextoTarifa();
    private final GestorComandos gestor         = new GestorComandos();
    private final VentaController ventaController = new VentaController(); // MVC (RA4)

    private final Map<String, ButacaContext> mapaButacas = new LinkedHashMap<>();
    private final Map<String, JToggleButton> mapaBotones = new LinkedHashMap<>();

    // ── Componentes de la GUI ─────────────────────────────────────────────
    private JPanel panelSala;
    private JLabel lblAsientosSeleccionados;
    private JLabel lblCantidad;
    private JLabel lblTotal;
    private JTextArea txtNotificaciones;
    private JComboBox<String> comboPelicula;
    private JComboBox<String> comboTarifa;
    private JComboBox<String> comboPago;
    private JTextField txtDni;
    private JTextField txtNombre;
    private JButton btnDeshacer;
    private JButton btnRehacer;
    private JButton btnConfirmar;
    private JButton btnCancelarTodo;

    public SalaCine() {
        initComponents();
        generarSalaGoogle();
        registrarObservadores();
    }

    // =========================================================================
    //  CONSTRUCCIÓN DE LA INTERFAZ
    // =========================================================================
    @SuppressWarnings("unchecked")
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("CinePlanet USS — Venta Interactiva de Entradas");
        getContentPane().setLayout(new BorderLayout(10, 10));
        ((JComponent) getContentPane()).setBorder(new EmptyBorder(10, 10, 10, 10));

        // ── Panel superior: función y datos del cliente ──────────────────
        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panelSuperior.add(new JLabel("Película:"));
        comboPelicula = new JComboBox<>(new String[]{
            "Avatar 3: Fuego y Cenizas", "Spider-Man: Más Allá del Multiverso", "Zootopia 2"
        });
        panelSuperior.add(comboPelicula);

        panelSuperior.add(new JLabel("DNI:"));
        txtDni = new JTextField(8);
        panelSuperior.add(txtDni);

        panelSuperior.add(new JLabel("Nombre:"));
        txtNombre = new JTextField(12);
        panelSuperior.add(txtNombre);

        add(panelSuperior, BorderLayout.NORTH);

        // ── Panel central: grilla de butacas (State) ─────────────────────
        panelSala = new JPanel();
        panelSala.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        add(panelSala, BorderLayout.CENTER);

        // ── Panel derecho: resumen (Observer) + tarifa (Strategy) ────────
        JPanel panelDerecho = new JPanel();
        panelDerecho.setLayout(new BoxLayout(panelDerecho, BoxLayout.Y_AXIS));
        panelDerecho.setPreferredSize(new Dimension(270, 0));
        panelDerecho.setBorder(new EmptyBorder(0, 10, 0, 0));

        panelDerecho.add(seccion("Resumen de compra"));
        lblAsientosSeleccionados = new JLabel("Asientos: (ninguno)");
        lblCantidad = new JLabel("Cantidad: 0");
        lblTotal = new JLabel("Total: S/ 0.00");
        lblTotal.setFont(lblTotal.getFont().deriveFont(Font.BOLD, 15f));
        panelDerecho.add(lblAsientosSeleccionados);
        panelDerecho.add(lblCantidad);
        panelDerecho.add(lblTotal);

        panelDerecho.add(Box.createVerticalStrut(10));
        panelDerecho.add(seccion("Tarifa (Strategy)"));
        comboTarifa = new JComboBox<>(ContextoTarifa.listarNombres());
        comboTarifa.addActionListener(this::onCambioTarifa);
        panelDerecho.add(comboTarifa);

        panelDerecho.add(Box.createVerticalStrut(10));
        panelDerecho.add(seccion("Método de pago (Adapter)"));
        comboPago = new JComboBox<>(new String[]{"EFECTIVO", "YAPE", "TARJETA"});
        panelDerecho.add(comboPago);

        panelDerecho.add(Box.createVerticalStrut(10));
        panelDerecho.add(seccion("Notificaciones (Observer)"));
        txtNotificaciones = new JTextArea(8, 20);
        txtNotificaciones.setEditable(false);
        txtNotificaciones.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 11));
        JScrollPane scroll = new JScrollPane(txtNotificaciones);
        panelDerecho.add(scroll);

        add(panelDerecho, BorderLayout.EAST);

        // ── Panel inferior: acciones (Command) ────────────────────────────
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        btnDeshacer = new JButton("↶ Deshacer");
        btnRehacer = new JButton("↷ Rehacer");
        btnCancelarTodo = new JButton("Liberar selección");
        btnConfirmar = new JButton("Confirmar compra");
        btnConfirmar.setFont(btnConfirmar.getFont().deriveFont(Font.BOLD));
        btnDeshacer.setEnabled(false);
        btnRehacer.setEnabled(false);

        btnDeshacer.addActionListener(this::onDeshacer);
        btnRehacer.addActionListener(this::onRehacer);
        btnCancelarTodo.addActionListener(this::onLiberarSeleccion);
        btnConfirmar.addActionListener(this::onConfirmarCompra);

        panelInferior.add(btnDeshacer);
        panelInferior.add(btnRehacer);
        panelInferior.add(btnCancelarTodo);
        panelInferior.add(btnConfirmar);
        add(panelInferior, BorderLayout.SOUTH);

        setSize(940, 640);
        setLocationRelativeTo(null);
    }

    private JLabel seccion(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(lbl.getFont().deriveFont(Font.BOLD, 12f));
        lbl.setBorder(new EmptyBorder(4, 0, 2, 0));
        return lbl;
    }

    /** Genera la grilla de butacas (5 filas x 8 columnas), cada una con su propio State. */
    private void generarSalaGoogle() {
        int filas = 5;
        int columnas = 8;
        panelSala.setLayout(new GridLayout(filas, columnas, 6, 6));

        for (int i = 0; i < filas; i++) {
            char letraFila = (char) ('A' + i);
            for (int j = 0; j < columnas; j++) {
                String codigo = letraFila + "" + (j + 1);

                ButacaContext butaca = new ButacaContext(codigo);
                mapaButacas.put(codigo, butaca);

                JToggleButton btn = new JToggleButton(codigo);
                btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
                btn.setFocusPainted(false);
                btn.addActionListener(e -> onClickButaca(codigo));

                panelSala.add(btn);
                mapaBotones.put(codigo, btn);
                pintarBoton(btn, butaca);
            }
        }

        // Demo: dos butacas ya vendidas de antemano, usando el propio ciclo de estados
        forzarOcupada("C4");
        forzarOcupada("C5");

        panelSala.revalidate();
        panelSala.repaint();
    }

    private void forzarOcupada(String codigo) {
        ButacaContext b = mapaButacas.get(codigo);
        b.seleccionar(); // LIBRE -> SELECCIONADA
        b.confirmar();   // SELECCIONADA -> OCUPADA
        pintarBoton(mapaBotones.get(codigo), b);
    }

    // =========================================================================
    //  OBSERVER — registro de observadores del carrito
    // =========================================================================
    private void registrarObservadores() {
        carrito.agregarObservador(new PanelResumenObserver());
        carrito.agregarObservador(new PanelNotificacionesObserver());
    }

    /** ConcreteObserver — refresca el resumen de compra cuando cambia el carrito. */
    private class PanelResumenObserver implements ObservadorVenta {
        @Override public void actualizar(CarritoCompra c) {
            String asientos = c.getCantidad() == 0 ? "(ninguno)" : c.getCodigosAsientos();
            lblAsientosSeleccionados.setText("Asientos: " + asientos);
            lblCantidad.setText("Cantidad: " + c.getCantidad());
            double total = contextoTarifa.calcularTotal(c.getPrecioBase(), c.getCantidad());
            lblTotal.setText(String.format("Total: S/ %.2f", total));
            btnDeshacer.setEnabled(gestor.hayDeshacer());
            btnRehacer.setEnabled(gestor.hayRehacer());
        }
    }

    /** ConcreteObserver — registra cada cambio en el panel de notificaciones. */
    private class PanelNotificacionesObserver implements ObservadorVenta {
        @Override public void actualizar(CarritoCompra c) {
            String hora = java.time.LocalTime.now().withNano(0).toString();
            txtNotificaciones.append("[" + hora + "] Carrito actualizado -> "
                + c.getCantidad() + " asiento(s): " + c.getCodigosAsientos() + "\n");
            txtNotificaciones.setCaretPosition(txtNotificaciones.getDocument().getLength());
        }
    }

    // =========================================================================
    //  COMMAND + STATE — manejo de clicks sobre butacas
    // =========================================================================
    private void onClickButaca(String codigo) {
        ButacaContext butaca = mapaButacas.get(codigo);

        if (butaca.estaOcupada()) {
            mapaBotones.get(codigo).setSelected(true); // ignora el click, ya vendida
            return;
        }

        if (butaca.estaLibre()) {
            gestor.ejecutar(new ComandoSeleccionarButaca(butaca, carrito));
        } else if (butaca.estaSeleccionada()) {
            gestor.ejecutar(new ComandoDeseleccionarButaca(butaca, carrito));
        }
        pintarBoton(mapaBotones.get(codigo), butaca);
    }

    private void onDeshacer(ActionEvent e) {
        if (gestor.deshacer()) repintarTodas();
    }

    private void onRehacer(ActionEvent e) {
        if (gestor.rehacer()) repintarTodas();
    }

    private void onLiberarSeleccion(ActionEvent e) {
        for (ButacaContext b : mapaButacas.values()) {
            if (b.estaSeleccionada()) {
                gestor.ejecutar(new ComandoDeseleccionarButaca(b, carrito));
            }
        }
        gestor.limpiarHistorial();
        repintarTodas();
    }

    private void repintarTodas() {
        for (Map.Entry<String, ButacaContext> entry : mapaButacas.entrySet()) {
            pintarBoton(mapaBotones.get(entry.getKey()), entry.getValue());
        }
    }

    private void pintarBoton(JToggleButton btn, ButacaContext butaca) {
        btn.setBackground(butaca.getEstado().getColor());
        btn.setForeground(butaca.estaLibre() ? Color.DARK_GRAY : Color.WHITE);
        btn.setSelected(!butaca.estaLibre());
        btn.setEnabled(!butaca.estaOcupada());
        btn.setToolTipText("Estado: " + butaca.getEstado().getNombre());
    }

    // =========================================================================
    //  STRATEGY — cambio de tarifa en tiempo de ejecución
    // =========================================================================
    private void onCambioTarifa(ActionEvent e) {
        String seleccion = (String) comboTarifa.getSelectedItem();
        contextoTarifa.setEstrategia(ContextoTarifa.obtenerEstrategia(seleccion));
        carrito.notificarObservadores(); // refresca el total con la nueva estrategia
    }

    // =========================================================================
    //  CIERRE DEL FLUJO — Builder (RA2) + Adapter de pago (RA2)
    // =========================================================================
    private void onConfirmarCompra(ActionEvent e) {
        if (carrito.getCantidad() == 0) {
            JOptionPane.showMessageDialog(this, "Selecciona al menos una butaca.",
                "Carrito vacío", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (txtDni.getText().trim().isEmpty() || txtNombre.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingresa DNI y nombre del cliente.",
                "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 1) STRATEGY: total según la tarifa elegida
        double total = contextoTarifa.calcularTotal(carrito.getPrecioBase(), carrito.getCantidad());

        // 2) Se delega TODO el proceso de venta al Controller (MVC).
        //    VentaController -> VentaService -> Builder + Adapter (RA2)
        //                                     -> ms-ventas (REST, RA4, best-effort)
        String metodo = (String) comboPago.getSelectedItem();
        String pelicula = (String) comboPelicula.getSelectedItem();
        String peliculaId = String.valueOf(comboPelicula.getSelectedIndex() + 1); // coincide con la semilla de ms-cartelera

        VentaService.ResultadoVenta resultado = ventaController.confirmarCompra(
            peliculaId, txtDni.getText(), txtNombre.getText(), pelicula, "Sala Interactiva",
            carrito.getCodigosAsientos(), (String) comboTarifa.getSelectedItem(), total, metodo
        );

        if (!resultado.pagoOk) {
            JOptionPane.showMessageDialog(this, "El pago no pudo procesarse. Intenta nuevamente.",
                "Pago rechazado", JOptionPane.ERROR_MESSAGE);
            return;
        }

        BoletaProducto boleta = resultado.boleta;
        txtNotificaciones.append("[REST] " + resultado.mensajeSincronizacion + "\n");
        txtNotificaciones.setCaretPosition(txtNotificaciones.getDocument().getLength());

        // 3) STATE: todas las butacas seleccionadas pasan a OCUPADA (venta confirmada)
        for (ButacaContext b : carrito.getButacas()) {
            b.confirmar();
        }
        repintarTodas();

        // 4) Se muestra la boleta final (reutiliza GUis.Boleta)
        String textoBoleta = boleta.toString() + "\n\n" + resultado.procesador.getRecibo(total, boleta.getIdBoleta());
        Boleta ventanaBoleta = new Boleta(textoBoleta);
        ventanaBoleta.setLocationRelativeTo(this);
        ventanaBoleta.setVisible(true);

        // 5) Se limpia el carrito y el historial para una nueva venta
        carrito.vaciar();
        gestor.limpiarHistorial();
    }

    // =========================================================================
    //  Punto de entrada independiente (pruebas del módulo)
    // =========================================================================
    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            // se mantiene el Look and Feel por defecto si Nimbus no está disponible
        }
        java.awt.EventQueue.invokeLater(() -> new SalaCine().setVisible(true));
    }
}
