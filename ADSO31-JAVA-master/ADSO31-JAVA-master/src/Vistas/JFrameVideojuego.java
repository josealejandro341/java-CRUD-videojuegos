/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Vistas;
import Controllers.ControllerVideojuego;
import Models.ModelVideojuego;
import Controllers.ControllerGenero;
import Models.ModelGenero;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import javax.swing.JOptionPane;

public class JFrameVideojuego extends javax.swing.JFrame {

    
    public JFrameVideojuego() {
        initComponents();
        jTextFieldId.setVisible(false);
        cargarGenerosEnCombo();
        listarTabla();
    }
    
    private void cargarGenerosEnCombo() {
        ControllerGenero generoControl = new ControllerGenero();
        List<ModelGenero> listaGeneros = generoControl.ObtenerGeneros();
        jComboBoxGenero.removeAllItems(); 
        for (ModelGenero genero : listaGeneros) {
            jComboBoxGenero.addItem(genero.getNombre());
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jTextFieldTitulo = new javax.swing.JTextField();
        jTextFieldEditor = new javax.swing.JTextField();
        jTextFieldPlataforma = new javax.swing.JTextField();
        jDateChooserFechaLanzamiento = new com.toedter.calendar.JDateChooser();
        jTextFieldDesarrollador = new javax.swing.JTextField();
        jTextFieldBuscar = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jButtonConsultar = new javax.swing.JButton();
        jButtonBorrar = new javax.swing.JButton();
        jButtonEditar = new javax.swing.JButton();
        jButtonRegistrar = new javax.swing.JButton();
        jButtonLimpiar = new javax.swing.JButton();
        jComboBoxGenero = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableVideojuegos = new javax.swing.JTable();
        jTextFieldId = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos de la Persona"));

        jLabel2.setText("Titulo");

        jLabel3.setText("Desarrollador");

        jLabel4.setText("Editor");

        jLabel5.setText("Fecha de Lanzamiento");

        jLabel6.setText("Plataforma");

        jLabel7.setText("Genero");

        jTextFieldEditor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldEditorActionPerformed(evt);
            }
        });

        jTextFieldPlataforma.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldPlataformaActionPerformed(evt);
            }
        });

        jTextFieldDesarrollador.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldDesarrolladorActionPerformed(evt);
            }
        });

        jTextFieldBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldBuscarActionPerformed(evt);
            }
        });

        jLabel9.setText("Consultar");

        jButtonConsultar.setText("Consultar");
        jButtonConsultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonConsultarActionPerformed(evt);
            }
        });

        jButtonBorrar.setText("Eliminar");
        jButtonBorrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonBorrarActionPerformed(evt);
            }
        });

        jButtonEditar.setText("Actualizar");
        jButtonEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonEditarActionPerformed(evt);
            }
        });

        jButtonRegistrar.setText("Registrar");
        jButtonRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonRegistrarActionPerformed(evt);
            }
        });

        jButtonLimpiar.setText("Limpiar");
        jButtonLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonLimpiarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButtonRegistrar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButtonEditar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButtonBorrar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButtonConsultar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButtonLimpiar)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel4)
                            .addComponent(jLabel3)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7)
                            .addComponent(jLabel9))
                        .addGap(51, 51, 51))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextFieldTitulo)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTextFieldDesarrollador, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jDateChooserFechaLanzamiento, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jComboBoxGenero, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jTextFieldEditor, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jTextFieldPlataforma, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addGap(119, 119, 119))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jTextFieldBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jTextFieldTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jTextFieldDesarrollador, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jTextFieldEditor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jDateChooserFechaLanzamiento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addGap(12, 12, 12)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextFieldPlataforma, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jComboBoxGenero, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTextFieldBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonRegistrar)
                    .addComponent(jButtonEditar)
                    .addComponent(jButtonBorrar)
                    .addComponent(jButtonConsultar)
                    .addComponent(jButtonLimpiar))
                .addGap(18, 18, 18))
        );

        jTableVideojuegos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jTableVideojuegos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableVideojuegosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTableVideojuegos);

        jTextFieldId.setText("jTextField1");
        jTextFieldId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldIdActionPerformed(evt);
            }
        });

        jLabel1.setText("CRUD con JAVA-MVC ");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel1)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 504, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jTextFieldId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(525, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 538, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(28, 28, 28))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(0, 15, Short.MAX_VALUE)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 341, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jTextFieldId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35))
        );

        jPanel2.getAccessibleContext().setAccessibleName("Datos del videojuego");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTextFieldIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldIdActionPerformed
        // TODO add your handling code here:
        jTextFieldId.setVisible(false);
    }//GEN-LAST:event_jTextFieldIdActionPerformed

    private void jTableVideojuegosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableVideojuegosMouseClicked
        // TODO add your handling code here:
        int fila = jTableVideojuegos.getSelectedRow(); // ✅ DECLARAR PRIMERO
        if (fila >= 0) {
            // Obtener valores de la fila seleccionada
            jTextFieldId.setText(jTableVideojuegos.getValueAt(fila, 0).toString());
            jTextFieldTitulo.setText(jTableVideojuegos.getValueAt(fila, 1).toString());
            jTextFieldDesarrollador.setText(jTableVideojuegos.getValueAt(fila, 2).toString());
            jTextFieldEditor.setText(jTableVideojuegos.getValueAt(fila, 3).toString());
            jDateChooserFechaLanzamiento.setDate((java.util.Date) jTableVideojuegos.getValueAt(fila, 4));
            jTextFieldPlataforma.setText(jTableVideojuegos.getValueAt(fila, 5).toString());
            jComboBoxGenero.setSelectedItem(jTableVideojuegos.getValueAt(fila, 6).toString());
            // Selecciona por nombre;
        }
    }//GEN-LAST:event_jTableVideojuegosMouseClicked

    private void jButtonLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonLimpiarActionPerformed
        // TODO add your handling code here:
        limpiarCampos();
    }//GEN-LAST:event_jButtonLimpiarActionPerformed

    private void jButtonRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonRegistrarActionPerformed
        // Validaciones rápidas
        if (jTextFieldTitulo.getText().isEmpty() ||
            jTextFieldDesarrollador.getText().isEmpty() ||
            jTextFieldEditor.getText().isEmpty() ||
            jDateChooserFechaLanzamiento.getDate() == null ||
            jTextFieldPlataforma.getText().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                "Por favor complete todos los campos.",
                "Validación",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Crear objeto persona
        ModelVideojuego v = new ModelVideojuego();
        v.setTitulo(jTextFieldTitulo.getText().trim());
        v.setDesarrollador(jTextFieldDesarrollador.getText().trim());
        v.setEditor(jTextFieldEditor.getText().trim());
        v.setFechaLanzamiento(jDateChooserFechaLanzamiento.getDate());
        v.setPlataforma(jTextFieldPlataforma.getText().trim());
        v.setGenero_id(jComboBoxGenero.getSelectedIndex() + 1); // 1=Admin, 2=Usuario, 3=Invitado

        // Llamar al controlador
        ControllerVideojuego ctrl = new ControllerVideojuego();
        if (ctrl.insertar(v)) {
            JOptionPane.showMessageDialog(this, "Videojuego registrado correctamente.");
            limpiarCampos();
            listarTabla(); // Actualiza la JTable si la tienes
        } else {
            JOptionPane.showMessageDialog(this, "Error al registrar en la base de datos.");
        }
    }//GEN-LAST:event_jButtonRegistrarActionPerformed

    private void jButtonEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonEditarActionPerformed
        // TODO add your handling code here:
        if (jTextFieldId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un videojuego de la tabla.", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }

        ModelVideojuego v = new ModelVideojuego();
        v.setId(Integer.parseInt(jTextFieldId.getText()));
        v.setTitulo(jTextFieldTitulo.getText().trim());
        v.setDesarrollador(jTextFieldDesarrollador.getText().trim());
        v.setEditor(jTextFieldEditor.getText().trim());
        v.setFechaLanzamiento(jDateChooserFechaLanzamiento.getDate());
        v.setPlataforma(jTextFieldPlataforma.getText().trim());
        v.setGenero_id(jComboBoxGenero.getSelectedIndex() + 1);

        ControllerVideojuego ctrl = new ControllerVideojuego();
        if (ctrl.actualizar(v)) {
            JOptionPane.showMessageDialog(this, "Videojuego actualizado correctamente.");
            limpiarCampos();
            listarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "Error al actualizar el videojuego.");
        }
    }//GEN-LAST:event_jButtonEditarActionPerformed

    private void jButtonBorrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonBorrarActionPerformed
        if (jTextFieldId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un videojuego de la tabla para eliminar.", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = Integer.parseInt(jTextFieldId.getText());
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de que desea eliminar este videojuego?",
            "Confirmar Eliminación",
            JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            ControllerVideojuego ctrl = new ControllerVideojuego();
            if (ctrl.eliminar(id)) {
                JOptionPane.showMessageDialog(this, "Videojuego eliminado correctamente.");
                limpiarCampos();
                listarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Error al intentar eliminar el videojuego.");
            }
        }
    }//GEN-LAST:event_jButtonBorrarActionPerformed

    private void jButtonConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonConsultarActionPerformed
        // TODO add your handling code here:
        String tituloBuscado = jTextFieldBuscar.getText().trim();
    
    // La validación ahora sí comprobará el contenido de la variable correcta
    if (tituloBuscado.isEmpty()) {
        JOptionPane.showMessageDialog(this,
            "Por favor, escriba el título que desea buscar.",
            "Campo de Búsqueda Vacío",
            JOptionPane.WARNING_MESSAGE);
        return;
    }

    ControllerVideojuego ctrl = new ControllerVideojuego();
    ModelVideojuego v = ctrl.buscarPorTitulo(tituloBuscado);

    if (v == null) {
        JOptionPane.showMessageDialog(this,
            "No se encontró ningún videojuego con el título: " + tituloBuscado,
            "Búsqueda sin Resultados",
            JOptionPane.INFORMATION_MESSAGE);
        limpiarCampos();
        return;
    }

    // Si se encuentra, se cargan los datos en el formulario
    jTextFieldId.setText(String.valueOf(v.getId()));
    jTextFieldTitulo.setText(v.getTitulo());
    jTextFieldDesarrollador.setText(v.getDesarrollador());
    jTextFieldEditor.setText(v.getEditor());
    jDateChooserFechaLanzamiento.setDate(v.getFechaLanzamiento());
    jTextFieldPlataforma.setText(v.getPlataforma());
    jComboBoxGenero.setSelectedIndex(v.getGenero_id() - 1);
    }//GEN-LAST:event_jButtonConsultarActionPerformed

    private void jTextFieldBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldBuscarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldBuscarActionPerformed

    private void jTextFieldDesarrolladorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldDesarrolladorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldDesarrolladorActionPerformed

    private void jTextFieldPlataformaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldPlataformaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldPlataformaActionPerformed

    private void jTextFieldEditorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldEditorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldEditorActionPerformed
    
    private void limpiarCampos() {
        jTextFieldId.setText("");
        jTextFieldTitulo.setText("");
        jTextFieldDesarrollador.setText("");
        jTextFieldEditor.setText("");
        jDateChooserFechaLanzamiento.setDate(null);
        jTextFieldPlataforma.setText("");
        if (jComboBoxGenero.getItemCount() > 0) {
            jComboBoxGenero.setSelectedIndex(0);
        }
        jTextFieldBuscar.setText("");
    }

    private void listarTabla() {
        ControllerVideojuego ctrl = new ControllerVideojuego();
        List<ModelVideojuego> lista = ctrl.listar();

        String[] columnas = {
            "ID", "Título", "Desarrollador", "Editor", 
            "Lanzamiento", "Plataforma", "Género"
        };
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
        jTableVideojuegos.setModel(modelo);
        modelo.setRowCount(0); // limpia tabla

        for (ModelVideojuego v : lista) {
            modelo.addRow(new Object[]{
                v.getId(),
                v.getTitulo(),
                v.getDesarrollador(),
                v.getEditor(),
                v.getFechaLanzamiento(),
                v.getPlataforma(),
                new ControllerGenero().obtenerNombrePorId(v.getGenero_id())
            });
        }
    }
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
            java.util.logging.Logger.getLogger(JFrameVideojuego.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(JFrameVideojuego.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(JFrameVideojuego.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(JFrameVideojuego.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new JFrameVideojuego().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonBorrar;
    private javax.swing.JButton jButtonConsultar;
    private javax.swing.JButton jButtonEditar;
    private javax.swing.JButton jButtonLimpiar;
    private javax.swing.JButton jButtonRegistrar;
    private javax.swing.JComboBox<String> jComboBoxGenero;
    private com.toedter.calendar.JDateChooser jDateChooserFechaLanzamiento;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableVideojuegos;
    private javax.swing.JTextField jTextFieldBuscar;
    private javax.swing.JTextField jTextFieldDesarrollador;
    private javax.swing.JTextField jTextFieldEditor;
    private javax.swing.JTextField jTextFieldId;
    private javax.swing.JTextField jTextFieldPlataforma;
    private javax.swing.JTextField jTextFieldTitulo;
    // End of variables declaration//GEN-END:variables
}