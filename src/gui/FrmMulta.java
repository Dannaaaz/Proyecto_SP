package gui;

import javax.swing.JFrame;
import net.sf.jasperreports.swing.JRViewer;
import Conexion.Conexion;
import java.awt.BorderLayout;
import java.io.File;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;
import negocio.MultaControl;
import negocio.PrestamoControl;

import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFileChooser;

import javax.swing.JOptionPane;
import javax.swing.filechooser.FileSystemView;
import net.sf.jasperreports.engine.JasperExportManager;

import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;

import Servicios.CorreoService;
import javax.swing.JPanel;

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
        this.cargarEquipos();
        cboUsuario.setEnabled(false);
        cboEquipo.setEnabled(false);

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
        cboUsuario.removeAllItems();

        DefaultTableModel modeloPrestamos
                = CONPRESTAMO.listar("", 1000, 1);

        for (int i = 0; i < modeloPrestamos.getRowCount(); i++) {

            String usuario = String.valueOf(
                    modeloPrestamos.getValueAt(i, 2)
            );

            cboUsuario.addItem(usuario);
        }
    }

    private void cargarEquipos() {

        cboEquipo.removeAllItems();

        DefaultTableModel modeloPrestamos
                = CONPRESTAMO.listar("", 1000, 1);

        for (int i = 0; i < modeloPrestamos.getRowCount(); i++) {

            String equipo = String.valueOf(
                    modeloPrestamos.getValueAt(i, 1)
            );

            cboEquipo.addItem(equipo);
        }

    }
// Limpia campos del formulario

    private void limpiar() {
        txtId.setText("");
        txtTipoMulta.setText("");
        txtDescripcion.setText("");
        txtValorMulta.setText("");

        cboEstado.setSelectedIndex(0);

        if (cboUsuario.getItemCount() > 0) {

            cboUsuario.setSelectedIndex(0);
        }
    }

    private int obtenerIdPrestamo() {

        String usuarioSeleccionado
                = (String) cboUsuario.getSelectedItem();

        DefaultTableModel modeloPrestamos
                = CONPRESTAMO.listar("", 1000, 1);

        for (int i = 0; i < modeloPrestamos.getRowCount(); i++) {

            String usuario = String.valueOf(
                    modeloPrestamos.getValueAt(i, 2)
            );

            if (usuario.equals(usuarioSeleccionado)) {

                return (int) modeloPrestamos.getValueAt(i, 0);
            }
        }

        return 0;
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
        btnEditar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnPagar = new javax.swing.JButton();
        cboNumPagina = new javax.swing.JComboBox<>();
        cboTotalPorPagina = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        btnVolver = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        btnReporte = new javax.swing.JButton();
        jLabel14 = new javax.swing.JLabel();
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
        cboUsuario = new javax.swing.JComboBox<>();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtDescripcion = new javax.swing.JTextArea();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        cboEquipo = new javax.swing.JComboBox<>();
        jPanel3 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));
        setTitle("EQUIPOS");

        tabGeneral.setBackground(new java.awt.Color(193, 204, 231));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(19, 36, 86));
        jLabel1.setText("Buscar:");

        txtBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBuscarActionPerformed(evt);
            }
        });

        btnBuscar.setBackground(new java.awt.Color(51, 102, 255));
        btnBuscar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnBuscar.setForeground(new java.awt.Color(255, 255, 255));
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

        lblTotalRegistros.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblTotalRegistros.setForeground(new java.awt.Color(19, 36, 86));
        lblTotalRegistros.setText("Cantidad de registros:");

        btnEditar.setBackground(new java.awt.Color(255, 204, 51));
        btnEditar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnEditar.setForeground(new java.awt.Color(255, 255, 255));
        btnEditar.setText("Editar");
        btnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarActionPerformed(evt);
            }
        });

        btnEliminar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnEliminar.setForeground(new java.awt.Color(204, 0, 0));
        btnEliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c32.png"))); // NOI18N
        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        btnPagar.setBackground(new java.awt.Color(67, 137, 42));
        btnPagar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnPagar.setForeground(new java.awt.Color(255, 255, 255));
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

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(19, 36, 86));
        jLabel10.setText("# Página");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(19, 36, 86));
        jLabel11.setText("Total de registros por página ");

        btnVolver.setBackground(new java.awt.Color(19, 36, 86));
        btnVolver.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnVolver.setForeground(new java.awt.Color(255, 255, 255));
        btnVolver.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c39.png"))); // NOI18N
        btnVolver.setText("VOLVER");
        btnVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverActionPerformed(evt);
            }
        });

        btnActualizar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnActualizar.setForeground(new java.awt.Color(0, 204, 153));
        btnActualizar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c38.png"))); // NOI18N
        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c14.png"))); // NOI18N

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c16.png"))); // NOI18N

        btnReporte.setBackground(new java.awt.Color(0, 153, 153));
        btnReporte.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnReporte.setForeground(new java.awt.Color(255, 255, 255));
        btnReporte.setText("Comprobante");
        btnReporte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReporteActionPerformed(evt);
            }
        });

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c44.png"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel10)
                        .addGap(47, 47, 47)
                        .addComponent(cboNumPagina, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(91, 91, 91)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel11)
                                .addGap(35, 35, 35)
                                .addComponent(cboTotalPorPagina, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(lblTotalRegistros, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(36, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnPagar, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnActualizar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnVolver)
                        .addGap(14, 14, 14))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(jLabel14)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnReporte, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addGap(18, 18, 18)
                                .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(27, 27, 27)
                                .addComponent(jLabel9)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel13)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, 18))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnEditar)
                    .addComponent(jLabel9, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel13, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnBuscar, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel1)
                        .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnReporte, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel14)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 392, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboNumPagina, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboTotalPorPagina, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10)
                    .addComponent(jLabel11))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblTotalRegistros, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 14, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnPagar)
                    .addComponent(btnEliminar))
                .addGap(29, 29, 29)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnVolver)
                    .addComponent(btnActualizar))
                .addGap(16, 16, 16))
        );

        tabGeneral.addTab("Lista", jPanel1);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(19, 36, 86));
        jLabel2.setText("Usuario:");

        txtValorMulta.setBackground(new java.awt.Color(193, 204, 231));

        btnGuardar.setBackground(new java.awt.Color(85, 176, 124));
        btnGuardar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });

        btnCancelar.setBackground(new java.awt.Color(197, 47, 47));
        btnCancelar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCancelar.setText("Cancelar");
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(19, 36, 86));
        jLabel7.setText("Descripcion:");

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(19, 36, 86));
        jLabel12.setText("Tipo multa:");

        cboEstado.setBackground(new java.awt.Color(193, 204, 231));
        cboEstado.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        cboEstado.setForeground(new java.awt.Color(19, 36, 86));
        cboEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "PENDIENTE", "PAGADO" }));
        cboEstado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboEstadoActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(19, 36, 86));
        jLabel3.setText("Valor multa:");

        txtTipoMulta.setBackground(new java.awt.Color(193, 204, 231));

        cboUsuario.setBackground(new java.awt.Color(193, 204, 231));

        txtDescripcion.setBackground(new java.awt.Color(193, 204, 231));
        txtDescripcion.setColumns(20);
        txtDescripcion.setRows(5);
        jScrollPane2.setViewportView(txtDescripcion);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(19, 36, 86));
        jLabel4.setText("Estado:");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(19, 36, 86));
        jLabel5.setText("Equipo:");

        cboEquipo.setBackground(new java.awt.Color(193, 204, 231));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(jLabel3)
                            .addComponent(jLabel7)
                            .addComponent(jLabel12))
                        .addGap(30, 30, 30))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5)
                            .addComponent(jLabel2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(cboUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 231, Short.MAX_VALUE)
                                .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtTipoMulta, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtValorMulta, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cboEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(17, 17, 17))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(cboEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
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
                    .addComponent(cboUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(cboEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel12)
                    .addComponent(txtTipoMulta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtValorMulta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(cboEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(49, 49, 49)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardar)
                    .addComponent(btnCancelar))
                .addContainerGap())
        );

        tabGeneral.addTab("Configuracion", jPanel2);

        jPanel3.setBackground(new java.awt.Color(19, 36, 86));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c42.png"))); // NOI18N

        jLabel8.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("GESTIÓN DE MULTAS");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel6)
                .addGap(18, 18, 18)
                .addComponent(jLabel8)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel6))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jLabel8)))
                .addContainerGap(17, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tabGeneral))
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tabGeneral))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Evento botón buscar
    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        this.listar(txtBuscar.getText(), false);    // Filtra resultados
    }//GEN-LAST:event_btnBuscarActionPerformed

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

            int fila = tablaListado.getSelectedRow();

            String id = String.valueOf(
                    tablaListado.getValueAt(fila, 0)
            );

            String usuario = String.valueOf(
                    tablaListado.getValueAt(fila, 1)
            );

            String equipo = String.valueOf(
                    tablaListado.getValueAt(fila, 2)
            );

            String tipo = String.valueOf(
                    tablaListado.getValueAt(fila, 3)
            );

            String descripcion = String.valueOf(
                    tablaListado.getValueAt(fila, 4)
            );

            // LIMPIAR FORMATO $ Y COMAS
            String valor = String.valueOf(
                    tablaListado.getValueAt(fila, 5)
            )
                    .replace("$", "")
                    .replace(",", "");

            String estado = String.valueOf(
                    tablaListado.getValueAt(fila, 6)
            );

            txtId.setText(id);

            txtTipoMulta.setText(tipo);

            txtDescripcion.setText(descripcion);

            txtValorMulta.setText(valor);

            cboEstado.setSelectedItem(estado);

            // USUARIO
            for (int i = 0; i < cboUsuario.getItemCount(); i++) {

                String item = cboUsuario.getItemAt(i);

                if (item.contains(usuario)) {

                    cboUsuario.setSelectedIndex(i);

                    break;
                }
            }

            // EQUIPO
            cboEquipo.setSelectedItem(equipo);

            tabGeneral.setEnabledAt(0, false);

            tabGeneral.setEnabledAt(1, true);

            tabGeneral.setSelectedIndex(1);

            this.accion = "editar";

            btnGuardar.setText("Actualizar");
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
                            3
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
                            3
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

    private void btnReporteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReporteActionPerformed
        try {

            Connection cn = Conexion.getInstancia().conectar();

            int fila = tablaListado.getSelectedRow();

            // VALIDAR SELECCION
            if (fila == -1) {

                JOptionPane.showMessageDialog(
                        null,
                        "Seleccione una multa"
                );

                return;
            }

            // OBTENER ID MULTA
            int idMulta = Integer.parseInt(
                    tablaListado.getValueAt(fila, 0).toString()
            );

            // OBTENER VALOR MULTA
            String valorTexto = tablaListado
                    .getValueAt(fila, 5)
                    .toString()
                    .replace("$", "")
                    .replace(",", "")
                    .trim();

            double valorMulta = Double.parseDouble(valorTexto);

            // VALIDAR VALOR
            if (valorMulta <= 0) {

                JOptionPane.showMessageDialog(
                        null,
                        "No se puede generar un reporte para una multa con valor 0"
                );

                return;
            }

            // NOMBRE REAL USUARIO
            String nombreUsuario = tablaListado
                    .getValueAt(fila, 1)
                    .toString();

            // NOMBRE SEGURO PARA ARCHIVOS
            String nombreArchivo = nombreUsuario
                    .replaceAll("[^a-zA-Z0-9]", "_");

            // OBTENER CORREO
            String correo = CON.obtenerCorreoUsuario(idMulta);

            // PARAMETROS
            Map<String, Object> parametros = new HashMap<>();

            parametros.put("ID_MULTA", idMulta);

            // GENERAR REPORTE
            JasperPrint jp = JasperFillManager.fillReport(
                    "src/reportes/comprobanteMulta.jasper",
                    parametros,
                    cn
            );

            // VISOR
            JRViewer viewer = new JRViewer(jp);

            // QUITAR TOOLBAR ORIGINAL
            viewer.remove(viewer.getComponent(0));

            // BOTON GUARDAR PDF
            JButton btnGuardarPDF = new JButton("Guardar PDF");

            // BOTON ENVIAR
            JButton btnEnviarUsuario = new JButton("Enviar a Usuario");

            // ACCION GUARDAR PDF
            btnGuardarPDF.addActionListener(e -> {

                try {

                    // TRADUCIR FILECHOOSER
                    UIManager.put("FileChooser.openButtonText", "Abrir");
                    UIManager.put("FileChooser.saveButtonText", "Guardar");
                    UIManager.put("FileChooser.cancelButtonText", "Cancelar");
                    UIManager.put("FileChooser.lookInLabelText", "Buscar en");
                    UIManager.put("FileChooser.fileNameLabelText", "Nombre del archivo");
                    UIManager.put("FileChooser.filesOfTypeLabelText", "Tipo de archivo");
                    UIManager.put("FileChooser.upFolderToolTipText", "Subir carpeta");
                    UIManager.put("FileChooser.homeFolderToolTipText", "Inicio");
                    UIManager.put("FileChooser.newFolderToolTipText", "Nueva carpeta");

                    // ABRIR EN ESCRITORIO
                    JFileChooser chooser = new JFileChooser(
                            FileSystemView.getFileSystemView().getHomeDirectory()
                    );

                    chooser.setDialogTitle("Guardar PDF");

                    // NOMBRE AUTOMATICO
                    chooser.setSelectedFile(
                            new File(
                                    "ComprobanteMulta_"
                                    + nombreArchivo
                                    + "_"
                                    + idMulta
                                    + ".pdf"
                            )
                    );

                    int opcion = chooser.showSaveDialog(null);

                    if (opcion == JFileChooser.APPROVE_OPTION) {

                        File archivo = chooser.getSelectedFile();

                        String ruta = archivo.getAbsolutePath();

                        // AGREGAR .pdf
                        if (!ruta.toLowerCase().endsWith(".pdf")) {

                            ruta += ".pdf";
                        }

                        // EXPORTAR PDF
                        JasperExportManager.exportReportToPdfFile(
                                jp,
                                ruta
                        );

                        JOptionPane.showMessageDialog(
                                null,
                                "PDF guardado correctamente"
                        );
                    }

                } catch (Exception ex) {

                    ex.printStackTrace();

                    JOptionPane.showMessageDialog(
                            null,
                            "Error al guardar PDF"
                    );
                }
            });

            // ACCION ENVIAR CORREO
            btnEnviarUsuario.addActionListener(e -> {

                try {

                    // RUTA TEMPORAL PDF
                    String rutaPDF
                            = System.getProperty("java.io.tmpdir")
                            + "ComprobanteMulta_"
                            + nombreArchivo
                            + "_"
                            + idMulta
                            + ".pdf";

                    // EXPORTAR PDF
                    JasperExportManager.exportReportToPdfFile(
                            jp,
                            rutaPDF
                    );

                    // ENVIAR CORREO
                    CorreoService.enviarCorreo(
                            correo,
                            nombreUsuario,
                            rutaPDF
                    );

                    JOptionPane.showMessageDialog(
                            null,
                            "Correo enviado correctamente"
                    );

                } catch (Exception ex) {

                    ex.printStackTrace();

                    JOptionPane.showMessageDialog(
                            null,
                            "Error al enviar correo"
                    );
                }
            });

            // PANEL BOTONES
            JPanel panelBotones = new JPanel();

            panelBotones.add(btnGuardarPDF);

            panelBotones.add(btnEnviarUsuario);

            // VENTANA MODAL
            JDialog ventana = new JDialog();

            ventana.setTitle("Comprobante de Multa");

            ventana.setModal(true);

            ventana.setSize(900, 700);

            ventana.setLocationRelativeTo(null);

            ventana.setLayout(new BorderLayout());

            ventana.add(viewer, BorderLayout.CENTER);

            ventana.add(panelBotones, BorderLayout.SOUTH);

            ventana.setDefaultCloseOperation(
                    JDialog.DISPOSE_ON_CLOSE
            );

            ventana.setVisible(true);

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    null,
                    "Error: " + e.getMessage()
            );
        }
    }//GEN-LAST:event_btnReporteActionPerformed

    // Muestra mensaje de error

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnPagar;
    private javax.swing.JButton btnReporte;
    private javax.swing.JButton btnVolver;
    private javax.swing.JComboBox<String> cboEquipo;
    private javax.swing.JComboBox<String> cboEstado;
    private javax.swing.JComboBox<String> cboNumPagina;
    private javax.swing.JComboBox<String> cboTotalPorPagina;
    private javax.swing.JComboBox<String> cboUsuario;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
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
