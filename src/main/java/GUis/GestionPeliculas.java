/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUis;

/**
 *
 * @author CRISTIAN CAMPOS
 */
import structures.ListaPelicula; // O import structures.ListaPelicula; (Revisa tu paquete)
import model.Pelicula;      // O import model.Pelicula;
import structures.NodoPelicula;  // Necesario para recorrer la lista
import javax.swing.table.DefaultTableModel;


public class GestionPeliculas extends javax.swing.JFrame {
   public static ListaPelicula listaPeliculas = new ListaPelicula();
    
// Modelo para manipular la tabla visualmente
    DefaultTableModel modelo;

    public GestionPeliculas() {
        initComponents();
        this.setLocationRelativeTo(null);
        this.setTitle("Gestión de Cartelera - Cineplanet");
        
        // 1. CONFIGURAR CABECERAS DE LA TABLA
        modelo = new DefaultTableModel();
        modelo.addColumn("TÍTULO");
        modelo.addColumn("GÉNERO");
        modelo.addColumn("DURACIÓN");
        modelo.addColumn("SINOPSIS");
        modelo.addColumn("FORMATO");
        modelo.addColumn("IDIOMA");
        modelo.addColumn("EDAD (+)");
        
        this.tblPeliculas.setModel(modelo);
        
        // 2. CARGAR DATOS (Si ya existen en memoria)
        actualizarTabla();
    }

    private void actualizarTabla() {
        // Limpiamos la tabla visual para no repetir datos
        modelo.setRowCount(0);
        
        // Obtenemos la cabeza de la lista global
        NodoPelicula actual = model.Cine.getListaPelicula().getCabeza();
        
        // Recorremos la lista enlazada
        while (actual != null) {
            Pelicula p = actual.getDato();
            
            // Creamos la fila visual
            Object[] fila = {
                p.getTitulo(),
                p.getGenero(),
                p.getDuracion() + " min",
                p.getSinopsis(),
                p.getFormato(),
                p.getIdioma(),
                "+" + p.getRestrinccion() // Tu atributo se llama 'restrinccion'
            };
            
            // La agregamos a la tabla
            modelo.addRow(fila);
            
            // Avanzamos al siguiente nodo
            actual = actual.getSgte();
        }
    }
    
    private void limpiarFormulario() {
        txtTitulo.setText("");
        txtTitulo.setText("");
        txtSinopsis.setText("");
        txtRestriccion.setText("");
        cboGenero.setSelectedIndex(0);
        txtTitulo.requestFocus(); // Pone el cursor en el título
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTitulo = new javax.swing.JLabel();
        jGenero = new javax.swing.JLabel();
        jDuracion = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        ButtonAgregarPeliculas = new javax.swing.JButton();
        txtDuracion = new javax.swing.JTextField();
        txtTitulo = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtSinopsis = new javax.swing.JTextField();
        txtRestriccion = new javax.swing.JTextField();
        cboGenero = new javax.swing.JComboBox<>();
        cboFormato = new javax.swing.JComboBox<>();
        cboIdioma = new javax.swing.JComboBox<>();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblPeliculas = new javax.swing.JTable();
        btnEliminar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jTitulo.setFont(new java.awt.Font("Segoe UI Semibold", 1, 12)); // NOI18N
        jTitulo.setText("Titulo:");

        jGenero.setFont(new java.awt.Font("Segoe UI Semibold", 1, 12)); // NOI18N
        jGenero.setText("Genero:");

        jDuracion.setFont(new java.awt.Font("Segoe UI Semibold", 1, 12)); // NOI18N
        jDuracion.setText("Duracion:");

        jLabel4.setBackground(new java.awt.Color(0, 0, 0));
        jLabel4.setFont(new java.awt.Font("Segoe UI Semibold", 1, 18)); // NOI18N
        jLabel4.setText("Gestion De Peliculas");

        ButtonAgregarPeliculas.setBackground(new java.awt.Color(204, 204, 204));
        ButtonAgregarPeliculas.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        ButtonAgregarPeliculas.setText("Agregar");
        ButtonAgregarPeliculas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonAgregarPeliculasActionPerformed(evt);
            }
        });

        txtDuracion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDuracionActionPerformed(evt);
            }
        });

        txtTitulo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTituloActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI Semibold", 1, 12)); // NOI18N
        jLabel1.setText("Sinopsis: ");

        jLabel2.setFont(new java.awt.Font("Segoe UI Semibold", 1, 12)); // NOI18N
        jLabel2.setText("Restriccion: ");

        jLabel3.setFont(new java.awt.Font("Segoe UI Semibold", 1, 12)); // NOI18N
        jLabel3.setText("Formato:");

        jLabel5.setFont(new java.awt.Font("Segoe UI Semibold", 1, 12)); // NOI18N
        jLabel5.setText("Idioma:");

        cboGenero.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Accion", "Terror ", "Comedia ", "Drama" }));

        cboFormato.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "2D", "3D", " " }));

        cboIdioma.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Español", "Subtitulada" }));

        tblPeliculas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Titulo", "Genero", "Duracion", "Sinopsis", "Restriccion", "Formato", "Idioma"
            }
        ));
        jScrollPane2.setViewportView(tblPeliculas);

        btnEliminar.setBackground(new java.awt.Color(204, 204, 204));
        btnEliminar.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        btnVolver.setBackground(new java.awt.Color(204, 204, 204));
        btnVolver.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        btnVolver.setText("Volver");
        btnVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(46, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 560, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jGenero, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jDuracion, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(18, 18, 18)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txtDuracion)
                                .addComponent(txtTitulo)
                                .addGroup(layout.createSequentialGroup()
                                    .addGap(51, 51, 51)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(txtSinopsis)
                                .addComponent(cboGenero, 0, 434, Short.MAX_VALUE)))
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(18, 18, 18)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtRestriccion)
                                .addComponent(cboFormato, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cboIdioma, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(ButtonAgregarPeliculas, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(65, 65, 65)
                            .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 69, Short.MAX_VALUE)
                            .addComponent(btnVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(43, 43, 43))))
                .addGap(25, 25, 25))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jGenero, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cboGenero, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtDuracion, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jDuracion)))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jTitulo)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtSinopsis, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtRestriccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(cboFormato, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(cboIdioma, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 22, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnEliminar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 44, Short.MAX_VALUE)
                    .addComponent(btnVolver, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(ButtonAgregarPeliculas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 342, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(79, 79, 79))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ButtonAgregarPeliculasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonAgregarPeliculasActionPerformed
        try {
        // 1. CAPTURAR DATOS DE LA VENTANA
        // (Asegúrate que tus cajitas se llamen así. Si no, cámbiales el nombre en Design)
        String titulo = txtTitulo.getText();
        String genero = cboGenero.getSelectedItem().toString();
        String formato = cboFormato.getSelectedItem().toString();
        String idioma = cboIdioma.getSelectedItem().toString();
        String sinopsis = txtSinopsis.getText();
        String duracionTxt = txtDuracion.getText();
        String restriccionTxt = txtRestriccion.getText();
        
        // 2. VALIDAR QUE NO ESTÉN VACÍOS
        if(titulo.isEmpty() || sinopsis.isEmpty() || duracionTxt.isEmpty() || restriccionTxt.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "⚠️ Faltan datos. Llene todo por favor.");
            return; // Detiene el código aquí
        }

        // 3. CONVERTIR TEXTO A NÚMEROS
        int duracion = Integer.parseInt(duracionTxt);
        int restriccion = Integer.parseInt(restriccionTxt);
        
        // 4. CREAR EL OBJETO PELÍCULA
        // Usamos el constructor exacto que tienes en model.Pelicula
        model.Pelicula nuevaPeli = new model.Pelicula(titulo, genero, duracion, sinopsis, restriccion, formato, idioma);
        
        // 5. GUARDAR EN LA LISTA GLOBAL (CINE)
        // Esta línea es la que conecta con tu memoria
        model.Cine.getListaPelicula().agregar(nuevaPeli);
        
        // 6. ACTUALIZAR LA TABLA VISUAL
        actualizarTabla(); // Llamamos al método que pinta la tabla
        
        // 7. LIMPIAR LAS CAJITAS
        txtTitulo.setText("");
        txtDuracion.setText("");
        txtSinopsis.setText("");
        txtRestriccion.setText("");
        txtTitulo.requestFocus();
        
        javax.swing.JOptionPane.showMessageDialog(this, " Película guardada correctamente.");
        
    } catch (NumberFormatException e) {
        javax.swing.JOptionPane.showMessageDialog(this, " Error: 'Duración' y 'Restricción' deben ser solo números.");
    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(this, " Error inesperado: " + e.getMessage());
    }
    }//GEN-LAST:event_ButtonAgregarPeliculasActionPerformed

    private void txtDuracionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDuracionActionPerformed
        
    }//GEN-LAST:event_txtDuracionActionPerformed

    private void txtTituloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTituloActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTituloActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        int fila = tblPeliculas.getSelectedRow();
        if(fila >= 0){
            
            String titulo = tblPeliculas.getValueAt(fila,0).toString();
            
            int respuesta = javax.swing.JOptionPane.showConfirmDialog(this, "¿Seguro que quieres eliminar la película:" + titulo + "?", "Confirmar Eliminación", 
            javax.swing.JOptionPane.YES_OPTION);
            
            if (respuesta == javax.swing.JOptionPane.YES_OPTION){
                
                model.Cine.getListaPelicula().eliminar(titulo);
                
                actualizarTabla();
                
                javax.swing.JOptionPane.showMessageDialog(this, "Película eliminada correctamente");
            }
        }else{
            javax.swing.JOptionPane.showMessageDialog(this, "Por favor, selecciona una fila de la tabla. ");
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnVolverActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
    /* Set the Nimbus look and feel */
    //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
    /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
     */
    try {
        for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
            if ("Nimbus".equals(info.getName())) {
                javax.swing.UIManager.setLookAndFeel(info.getClassName());
                break;
            }
        }
    } catch (ClassNotFoundException ex) {
        java.util.logging.Logger.getLogger(GestionPeliculas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    } catch (InstantiationException ex) {
        java.util.logging.Logger.getLogger(GestionPeliculas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    } catch (IllegalAccessException ex) {
        java.util.logging.Logger.getLogger(GestionPeliculas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    } catch (javax.swing.UnsupportedLookAndFeelException ex) {
        java.util.logging.Logger.getLogger(GestionPeliculas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    }
    //</editor-fold>
    //</editor-fold>

    /* Create and display the form */
    java.awt.EventQueue.invokeLater(new Runnable() {
        public void run() {
            new GestionPeliculas().setVisible(true);
        }
    });
}
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ButtonAgregarPeliculas;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JComboBox<String> cboFormato;
    private javax.swing.JComboBox<String> cboGenero;
    private javax.swing.JComboBox<String> cboIdioma;
    private javax.swing.JLabel jDuracion;
    private javax.swing.JLabel jGenero;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel jTitulo;
    private javax.swing.JTable tblPeliculas;
    private javax.swing.JTextField txtDuracion;
    private javax.swing.JTextField txtRestriccion;
    private javax.swing.JTextField txtSinopsis;
    private javax.swing.JTextField txtTitulo;
    // End of variables declaration//GEN-END:variables
}
