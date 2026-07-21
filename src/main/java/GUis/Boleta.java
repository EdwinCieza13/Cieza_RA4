package GUis;

import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.*;

/**
 * Boleta — Ventana de comprobante de venta.
 * Ahora recibe el texto final (Builder + Adapter de pago) y lo muestra
 * en un panel de solo lectura, con opción de "Cerrar".
 */
public class Boleta extends javax.swing.JFrame {

    private JTextArea txtBoleta;

    /** Constructor original, se mantiene por compatibilidad. */
    public Boleta() {
        this("(sin datos de boleta)");
    }

    /** Constructor usado desde SalaCine al confirmar una compra. */
    public Boleta(String textoBoleta) {
        initComponents();
        txtBoleta.setText(textoBoleta);
        txtBoleta.setCaretPosition(0);
    }

    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("CinePlanet USS — Boleta de Venta");
        getContentPane().setLayout(new BorderLayout());

        txtBoleta = new JTextArea();
        txtBoleta.setEditable(false);
        txtBoleta.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        txtBoleta.setMargin(new java.awt.Insets(10, 10, 10, 10));

        JScrollPane scroll = new JScrollPane(txtBoleta);
        getContentPane().add(scroll, BorderLayout.CENTER);

        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.addActionListener(e -> dispose());
        JPanel panelBoton = new JPanel();
        panelBoton.add(btnCerrar);
        getContentPane().add(panelBoton, BorderLayout.SOUTH);

        setSize(420, 400);
        setLocationRelativeTo(null);
    }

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
        java.awt.EventQueue.invokeLater(() -> new Boleta().setVisible(true));
    }
}
