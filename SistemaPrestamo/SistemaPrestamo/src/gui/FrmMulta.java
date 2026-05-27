package gui;

import entidades.Prestamo;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;
import negocio.MultaControl;
import negocio.PrestamoControl;

import javax.swing.JOptionPane;

public class FrmMulta extends javax.swing.JInternalFrame {

    private final MultaControl CON;
    private final PrestamoControl CONPRESTAMO;

    private String accion;

    private int totalPorPagina = 10;
    private int numPagina = 1;
    private boolean primeraCarga = true;
    private int totalRegistros;

    public FrmMulta() {
        initComponents(); // Inicializa componentes gráficos

        this.CON = new MultaControl();
        this.CONPRESTAMO = new PrestamoControl();

        this.paginar();
        this.listar("", false);
        this.cargarPrestamos();

        this.primeraCarga = false;

        tabGeneral.setEnabledAt(1, false);

        this.accion = "guardar";

        txtId.setVisible(false);

        setTitle("CONTROL MULTAS");

        this.setClosable(true);
        this.setIconifiable(true);
        this.setMaximizable(true);
        this.setResizable(true);

        HerramientasGUI.optimizarVentana(this);
    }
    // Método para configurar la paginación

    private void paginar() {
        int totalPaginas;

        this.totalRegistros = this.CON.total();

        this.totalPorPagina = Integer.parseInt(
                (String) cboTotalPorPagina.getSelectedItem()
        );

        totalPaginas = (int) Math.ceil(
                (double) this.totalRegistros / this.totalPorPagina
        );

        if (totalPaginas == 0) {
            totalPaginas = 1;
        }

        cboNumPagina.removeAllItems();

        for (int i = 1; i <= totalPaginas; i++) {

            cboNumPagina.addItem(
                    Integer.toString(i)
            );
        }

        cboNumPagina.setSelectedIndex(0);
    }

    // Método para listar datos en la tabla
    private void listar(String texto, boolean paginar) {
        this.totalPorPagina = Integer.parseInt(
                (String) cboTotalPorPagina.getSelectedItem()
        );

        if ((String) cboNumPagina.getSelectedItem() != null) {
            this.numPagina = Integer.parseInt(
                    (String) cboNumPagina.getSelectedItem()
            );
        }

        int pagina = paginar ? this.numPagina : 1;

        // Usamos directamente el DefaultTableModel que devuelve MultaControl
        DefaultTableModel modelo = this.CON.listar(
                texto,
                this.totalPorPagina,
                pagina
        );

        tablaListado.setModel(modelo);

        TableRowSorter<TableModel> orden = new TableRowSorter<>(tablaListado.getModel());
        tablaListado.setRowSorter(orden);

        lblTotalRegistros.setText("Total registros: " + this.CON.total());
    }

// Método para cargar préstamos en el combo
    private void cargarPrestamos() {
        cboPrestamo.removeAllItems();

        // Usamos el DefaultTableModel que devuelve PrestamoControl
        DefaultTableModel modeloPrestamos = CONPRESTAMO.listar("", 1000, 1);

        // Recorremos las filas del modelo para extraer ID y Usuario
        for (int i = 0; i < modeloPrestamos.getRowCount(); i++) {
            int idPrestamo = (int) modeloPrestamos.getValueAt(i, 0);   // Columna ID
            String nombreUsuario = (String) modeloPrestamos.getValueAt(i, 2); // Columna USUARIO
            cboPrestamo.addItem(idPrestamo + " - " + nombreUsuario);
        }
    }
// Limpia campos del formulario

    private void limpiar() {
        txtId.setText("");
        txtTipoMulta.setText("");
        txtDescripcion.setText("");
        txtValorMulta.setText("");

        cboEstado.setSelectedIndex(0);

        if (cboPrestamo.getItemCount() > 0) {

            cboPrestamo.setSelectedIndex(0);
        }
    }

    private int obtenerIdPrestamo() {

        String item = (String) cboPrestamo.getSelectedItem();

        String[] partes = item.split(" - ");

        return Integer.parseInt(partes[0]);
    }

    private void mensajeError(String mensaje) {

        JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Sistema",
                JOptionPane.ERROR_MESSAGE
        );
    }

    private void mensajeOk(String mensaje) {

        JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Sistema",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jProgressBar1 = new javax.swing.JProgressBar();
        tabGeneral = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtBuscar = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaListado = new javax.swing.JTable();
        lblTotalRegistros = new javax.swing.JLabel();
        btnNuevo = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnPagar = new javax.swing.JButton();
        cboNumPagina = new javax.swing.JComboBox<>();
        cboTotalPorPagina = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        btnVolver = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtValorMulta = new javax.swing.JTextField();
        btnGuardar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        txtId = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        cboEstado = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        txtTipoMulta = new javax.swing.JTextField();
        cboPrestamo = new javax.swing.JComboBox<>();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtDescripcion = new javax.swing.JTextArea();
        jLabel4 = new javax.swing.JLabel();

        setTitle("EQUIPOS");
        setBackground(new java.awt.Color(255, 255, 255));

        tabGeneral.setBackground(new java.awt.Color(175, 206, 227));
        tabGeneral.setForeground(new java.awt.Color(0, 0, 0));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setText("Buscar:");

        txtBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBuscarActionPerformed(evt);
            }
        });

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        tablaListado.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        tablaListado.setShowGrid(false);
        jScrollPane1.setViewportView(tablaListado);

        lblTotalRegistros.setText("Cantidad de registros:");

        btnNuevo.setText("Nuevo");
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });

        btnEditar.setText("Editar");
        btnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarActionPerformed(evt);
            }
        });

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        btnPagar.setText("Pagado");
        btnPagar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPagarActionPerformed(evt);
            }
        });

        cboNumPagina.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboNumPaginaActionPerformed(evt);
            }
        });

        cboTotalPorPagina.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "10", "20", "50", "100", "200", "500" }));
        cboTotalPorPagina.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboTotalPorPaginaActionPerformed(evt);
            }
        });

        jLabel10.setText("# Página");

        jLabel11.setText("Total de registros por página ");

        btnVolver.setText("VOLVER");
        btnVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverActionPerformed(evt);
            }
        });

        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel10)
                                .addGap(47, 47, 47)
                                .addComponent(cboNumPagina, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(3, 3, 3)
                                .addComponent(btnActualizar)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel11)
                                .addGap(35, 35, 35)
                                .addComponent(cboTotalPorPagina, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(btnPagar, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnVolver)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblTotalRegistros, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap())
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(18, 18, 18)
                        .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(22, 22, 22))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnBuscar))
                        .addGap(29, 29, 29))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnNuevo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnEditar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)))
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 394, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboNumPagina, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboTotalPorPagina, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10)
                    .addComponent(jLabel11)
                    .addComponent(btnActualizar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnPagar)
                    .addComponent(btnEliminar)
                    .addComponent(lblTotalRegistros, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnVolver))
                .addContainerGap())
        );

        tabGeneral.addTab("Lista", jPanel1);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setText("Usuario:");

        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });

        btnCancelar.setText("Cancelar");
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });

        jLabel7.setText("Descripcion:");

        jLabel12.setText("Tipo multa:");

        cboEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "PENDIENTE", "PAGADO" }));
        cboEstado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboEstadoActionPerformed(evt);
            }
        });

        jLabel3.setText("Valor multa:");

        txtDescripcion.setColumns(20);
        txtDescripcion.setRows(5);
        jScrollPane2.setViewportView(txtDescripcion);

        jLabel4.setText("Estado:");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel7)
                    .addComponent(jLabel12)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel4)
                        .addComponent(jLabel3)))
                .addGap(30, 30, 30)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(cboPrestamo, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 201, Short.MAX_VALUE)
                        .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtTipoMulta, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtValorMulta, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cboEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(17, 17, 17))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(btnGuardar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnCancelar)
                .addGap(30, 30, 30))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboPrestamo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(txtTipoMulta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtValorMulta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(89, 89, 89)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardar)
                    .addComponent(btnCancelar))
                .addContainerGap())
        );

        tabGeneral.addTab("Configuracion", jPanel2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tabGeneral))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabGeneral)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Evento botón buscar
    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        this.listar(txtBuscar.getText(), false);    // Filtra resultados
    }//GEN-LAST:event_btnBuscarActionPerformed

    // Evento botón nuevo
    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        tabGeneral.setEnabledAt(0, false);
        tabGeneral.setEnabledAt(1, true);

        tabGeneral.setSelectedIndex(1);

        this.accion = "guardar";

        btnGuardar.setText("Guardar");

        this.limpiar();
    }//GEN-LAST:event_btnNuevoActionPerformed

    // Evento botón cancelar
    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        this.limpiar(); // Limpia campos
        tabGeneral.setEnabledAt(1, false); // Desactiva configuración
        tabGeneral.setEnabledAt(0, true); // Activa lista
        tabGeneral.setSelectedIndex(0); // Cambia a lista
    }//GEN-LAST:event_btnCancelarActionPerformed

    // Evento botón guardar
    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        // Validación tipo multa
        if (txtTipoMulta.getText().length() == 0
                || txtTipoMulta.getText().length() > 100) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debes ingresar un tipo de multa válido.",
                    "Sistema",
                    JOptionPane.WARNING_MESSAGE
            );

            txtTipoMulta.requestFocus();

            return;
        }

        // Validación descripción
        if (txtDescripcion.getText().length() == 0
                || txtDescripcion.getText().length() > 255) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debes ingresar una descripción válida.",
                    "Sistema",
                    JOptionPane.WARNING_MESSAGE
            );

            txtDescripcion.requestFocus();

            return;
        }

        double valorMulta;

        // Validación número
        try {

            valorMulta = Double.parseDouble(
                    txtValorMulta.getText()
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "El valor de la multa debe ser numérico.",
                    "Sistema",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        String resp;

        // INSERTAR
        if (txtId.getText().isEmpty()) {

            resp = this.CON.insertar(
                    obtenerIdPrestamo(),
                    txtTipoMulta.getText(),
                    txtDescripcion.getText(),
                    valorMulta,
                    (String) cboEstado.getSelectedItem()
            );

        } else {

            // EDITAR
            resp = this.CON.editar(
                    Integer.parseInt(txtId.getText()),
                    obtenerIdPrestamo(),
                    txtTipoMulta.getText(),
                    txtDescripcion.getText(),
                    valorMulta,
                    (String) cboEstado.getSelectedItem()
            );
        }

        // Resultado
        if (resp.equals("OK")) {

            this.mensajeOk("Registrado correctamente");

            this.limpiar();

            this.listar("", false);

            tabGeneral.setEnabledAt(1, false);
            tabGeneral.setEnabledAt(0, true);

            tabGeneral.setSelectedIndex(0);

        } else {

            this.mensajeError(resp);
        }

    }//GEN-LAST:event_btnGuardarActionPerformed

    // Evento botón editar
    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        if (tablaListado.getSelectedRowCount() == 1) {

            String id = String.valueOf(
                    tablaListado.getValueAt(
                            tablaListado.getSelectedRow(),
                            0
                    )
            );

            String usuario = String.valueOf(
                    tablaListado.getValueAt(
                            tablaListado.getSelectedRow(),
                            1
                    )
            );

            String tipo = String.valueOf(
                    tablaListado.getValueAt(
                            tablaListado.getSelectedRow(),
                            2
                    )
            );

            String descripcion = String.valueOf(
                    tablaListado.getValueAt(
                            tablaListado.getSelectedRow(),
                            3
                    )
            );

            String valor = String.valueOf(
                    tablaListado.getValueAt(
                            tablaListado.getSelectedRow(),
                            4
                    )
            );

            String estado = String.valueOf(
                    tablaListado.getValueAt(
                            tablaListado.getSelectedRow(),
                            5
                    )
            );

            txtId.setText(id);

            txtTipoMulta.setText(tipo);

            txtDescripcion.setText(descripcion);

            txtValorMulta.setText(valor);

            cboEstado.setSelectedItem(estado);

            // Buscar usuario en combo
            for (int i = 0; i < cboPrestamo.getItemCount(); i++) {

                String item = cboPrestamo.getItemAt(i);

                if (item.contains(usuario)) {

                    cboPrestamo.setSelectedIndex(i);

                    break;
                }
            }

            tabGeneral.setEnabledAt(0, false);
            tabGeneral.setEnabledAt(1, true);

            tabGeneral.setSelectedIndex(1);

            this.accion = "editar";

            btnGuardar.setText("Actualizar");

        } else {

            this.mensajeError(
                    "Seleccione 1 registro para editar."
            );
        }
    }//GEN-LAST:event_btnEditarActionPerformed

    // Evento desactivar
    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        if (tablaListado.getSelectedRowCount() == 1) {

            String id = String.valueOf(
                    tablaListado.getValueAt(
                            tablaListado.getSelectedRow(),
                            0
                    )
            );

            String tipo = String.valueOf(
                    tablaListado.getValueAt(
                            tablaListado.getSelectedRow(),
                            2
                    )
            );

            UIManager.put(
                    "OptionPane.yesButtonText",
                    "Sí"
            );

            UIManager.put(
                    "OptionPane.noButtonText",
                    "No"
            );

            if (JOptionPane.showConfirmDialog(
                    this,
                    "¿Deseas eliminar la multa: " + tipo + "?",
                    "Eliminar",
                    JOptionPane.YES_NO_OPTION
            ) == 0) {

                String resp = this.CON.eliminar(
                        Integer.parseInt(id)
                );

                if (resp.equals("OK")) {

                    this.mensajeOk(
                            "Multa eliminada correctamente."
                    );

                    this.listar("", false);

                } else {

                    this.mensajeError(resp);
                }
            }

        } else {

            mensajeError(
                    "Seleccione un registro para eliminar."
            );
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    // Evento activar
    private void btnPagarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPagarActionPerformed
        if (tablaListado.getSelectedRowCount() == 1) {

            String id = String.valueOf(
                    tablaListado.getValueAt(
                            tablaListado.getSelectedRow(),
                            0
                    )
            );

            String tipo = String.valueOf(
                    tablaListado.getValueAt(
                            tablaListado.getSelectedRow(),
                            2
                    )
            );

            UIManager.put("OptionPane.yesButtonText", "Sí");
            UIManager.put("OptionPane.noButtonText", "No");

            if (JOptionPane.showConfirmDialog(
                    this,
                    "¿Deseas marcar como pagada la multa: " + tipo + "?",
                    "Pagar multa",
                    JOptionPane.YES_NO_OPTION
            ) == 0) {

                String resp = this.CON.pagar(Integer.parseInt(id));

                if (resp.equals("OK")) {
                    this.mensajeOk("Multa pagada correctamente.");
                    this.listar("", false);
                } else {
                    this.mensajeError(resp);
                }
            }

        } else {
            mensajeError("Seleccione un registro para pagar.");
        }
    }//GEN-LAST:event_btnPagarActionPerformed

    // Evento cambio de página
    private void cboNumPaginaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboNumPaginaActionPerformed
        if (!this.primeraCarga) {

            this.listar("", true);
        }
    }//GEN-LAST:event_cboNumPaginaActionPerformed

    // Evento cambio de cantidad por página
    private void cboTotalPorPaginaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboTotalPorPaginaActionPerformed
        this.paginar();
    }//GEN-LAST:event_cboTotalPorPaginaActionPerformed

    // Evento estado (sin uso)
    private void cboEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboEstadoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboEstadoActionPerformed

    // Botón volver (cierra ventana)
    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnVolverActionPerformed

    // Botón actualizar lista
    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        listar("", false);
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void txtBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBuscarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtBuscarActionPerformed

    // Muestra mensaje de error

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btnPagar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JComboBox<String> cboEstado;
    private javax.swing.JComboBox<String> cboNumPagina;
    private javax.swing.JComboBox<String> cboPrestamo;
    private javax.swing.JComboBox<String> cboTotalPorPagina;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JProgressBar jProgressBar1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblTotalRegistros;
    private javax.swing.JTabbedPane tabGeneral;
    private javax.swing.JTable tablaListado;
    private javax.swing.JTextField txtBuscar;
    private javax.swing.JTextArea txtDescripcion;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtTipoMulta;
    private javax.swing.JTextField txtValorMulta;
    // End of variables declaration//GEN-END:variables
}
