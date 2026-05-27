package gui;

// Importación de clases necesarias
import entidades.Equipo; // Clase entidad que representa un equipo
import java.util.List; // Para manejar listas de datos
import javax.swing.JOptionPane; // Para mostrar mensajes emergentes
import javax.swing.UIManager; // Para personalizar textos de componentes
import javax.swing.table.DefaultTableModel; // Modelo de tabla
import javax.swing.table.TableModel; // Interfaz del modelo de tabla
import javax.swing.table.TableRowSorter; // Para ordenar filas en la tabla
import negocio.EquipoControl; // Clase de control (lógica de negocio)

public class FrmEquipo extends javax.swing.JInternalFrame {

    public static boolean obligarCaracteristicas = false;
    public static boolean caracteristicasCompletadas = false;
    // Instancia del controlador de equipos
    private final EquipoControl CON;

    // Variable para saber si se está guardando o editando
    private String accion;

    // Variable para almacenar nombre anterior (posible validación futura)
    private String nombreAnt;

    // Cantidad de registros por página
    private int totalPorPagina = 10;

    // Número de página actual
    private int numPagina = 1;

    // Controla si es la primera carga del formulario
    private boolean primeraCarga = true;

    // Total de registros en base de datos
    private int totalRegistros;
    private FrmEquipoIndividual frmequipoindividual;
    private FrmCaracteristicasEquipo frmcaracteristicasequipos;

    private javax.swing.JPanel panelBloqueo;

    public FrmEquipo() {

        initComponents(); // Inicializa componentes gráficos

        // EVENTO PARA CONTROLAR EL CIERRE
        this.addInternalFrameListener(
                new javax.swing.event.InternalFrameAdapter() {

            @Override
            public void internalFrameClosing(
                    javax.swing.event.InternalFrameEvent e
            ) {

                // SI ESTA OBLIGADO A REGISTRAR CARACTERISTICAS
                if (obligarCaracteristicas) {

                    mensajeError(
                            "Debe registrar las especificaciones "
                            + "del equipo antes de salir."
                    );

                    // EVITA QUE SE CIERRE
                    setDefaultCloseOperation(
                            javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE
                    );

                } else {

                    // PERMITE CERRAR NORMALMENTE
                    setDefaultCloseOperation(
                            javax.swing.WindowConstants.DISPOSE_ON_CLOSE
                    );

                    dispose();
                }
            }
        });

        this.CON = new EquipoControl(); // Inicializa controlador

        this.paginar(); // Configura paginación

        this.listar("", false); // Lista datos sin filtro

        this.primeraCarga = false; // Indica que ya cargó por primera vez

        tabGeneral.setEnabledAt(1, false); // Desactiva pestaña configuración

        this.accion = "guardar"; // Acción por defecto

        txtId.setVisible(false); // Campo ID oculto

        setTitle("CONTROL EQUIPOS"); // Título de la ventana

        this.setClosable(true);

        this.setIconifiable(true);

        this.setMaximizable(true);

        this.setResizable(true);

        HerramientasGUI.optimizarVentana(this);

        cboEstado.setVisible(false);
    }

    // Método para configurar la paginación
    private void paginar() {
        int totalPaginas;
        // Obtiene total de registros
        this.totalRegistros = this.CON.total();

        // Obtiene cantidad por página seleccionada
        this.totalPorPagina = Integer.parseInt((String) cboTotalPorPagina.getSelectedItem());

        // Calcula total de páginas
        totalPaginas = (int) (Math.ceil((double) this.totalRegistros / this.totalPorPagina));

        // Si no hay registros, deja al menos una página
        if (totalPaginas == 0) {
            totalPaginas = 1;
        }

        // Limpia combo de páginas
        cboNumPagina.removeAllItems();

        // Llena combo con número de páginas
        for (int i = 1; i <= totalPaginas; i++) {
            cboNumPagina.addItem(Integer.toString(i));
        }

        // Selecciona primera página
        cboNumPagina.setSelectedIndex(0);
    }

    // Método para listar datos en la tabla
    private void listar(String texto, boolean paginar) {
        // Obtiene cantidad por página
        this.totalPorPagina = Integer.parseInt((String) cboTotalPorPagina.getSelectedItem());

        // Obtiene página actual si existe
        if ((String) cboNumPagina.getSelectedItem() != null) {
            this.numPagina = Integer.parseInt((String) cboNumPagina.getSelectedItem());
        }

        // Determina página a mostrar
        int pagina = paginar ? this.numPagina : 1;

        // Obtiene lista desde el controlador
        List<Equipo> lista = this.CON.listar(texto, this.totalPorPagina, pagina);

        // Encabezados de la tabla
        String[] titulos = {
            "ID",
            "NOMBRE",
            "TIPO",
            "ESTADO",
            "CANTIDAD",
            "CANTIDAD INICIAL"
        };

        // Modelo de tabla no editable
        DefaultTableModel modelo = new DefaultTableModel(null, titulos) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // Llena la tabla con datos
        for (Equipo item : lista) {
            modelo.addRow(new Object[]{
                item.getIdEquipo(),
                item.getNombreEquipo(),
                item.getDescripcion(),
                item.getEstado(),
                item.getCantidad(),
                item.getCantidadInicial()
            });
        }

        // Asigna modelo a la tabla
        tablaListado.setModel(modelo);

        // Permite ordenar columnas
        TableRowSorter<TableModel> orden = new TableRowSorter<>(tablaListado.getModel());
        tablaListado.setRowSorter(orden);

        // Muestra total de registros
        lblTotalRegistros.setText("Total registros: " + this.CON.total());
    }

    // Limpia campos del formulario
    private void limpiar() {
        txtId.setText(""); // Limpia ID
        txtNombre.setText(""); // Limpia nombre
        cboDescripcion.setSelectedIndex(0); // Resetea tipo
        txtCantidad.setText("1"); // Cantidad por defecto
        cboEstado.setSelectedIndex(0); // Estado por defecto
    }

    private void bloquearSistema(
            java.awt.Container contenedor,
            boolean estado
    ) {

        for (java.awt.Component c : contenedor.getComponents()) {

            // NO BLOQUEAR EL BOTON CARACTERISTICAS
            if (c == btnCaracteristicas) {
                continue;
            }

            c.setEnabled(estado);

            // RECORRER COMPONENTES HIJOS
            if (c instanceof java.awt.Container) {

                bloquearSistema(
                        (java.awt.Container) c,
                        estado
                );
            }
        }

        // ASEGURAR QUE SIEMPRE ESTE ACTIVO
        btnCaracteristicas.setEnabled(true);
    }

    private void bloquearAplicacion(
            boolean estado
    ) {

        java.awt.Container parent
                = this.getDesktopPane();

        if (parent == null) {
            return;
        }

        for (java.awt.Component c : parent.getComponents()) {

            // NO BLOQUEAR ESTE FRAME
            if (c == this) {
                continue;
            }

            c.setEnabled(estado);
        }
    }

    private void activarModoBloqueo(
            boolean activar
    ) {

        javax.swing.JDesktopPane desktop
                = this.getDesktopPane();

        if (desktop == null) {
            return;
        }

        // ACTIVAR BLOQUEO
        if (activar) {

            panelBloqueo = new javax.swing.JPanel();

            panelBloqueo.setOpaque(false);

            panelBloqueo.setBounds(
                    0,
                    0,
                    desktop.getWidth(),
                    desktop.getHeight()
            );

            // CONSUMIR EVENTOS
            panelBloqueo.addMouseListener(
                    new java.awt.event.MouseAdapter() {
            });

            panelBloqueo.addKeyListener(
                    new java.awt.event.KeyAdapter() {
            });

            desktop.setLayer(
                    panelBloqueo,
                    javax.swing.JLayeredPane.MODAL_LAYER
            );

            desktop.add(panelBloqueo);

            panelBloqueo.setVisible(true);

        } else {

            // DESACTIVAR BLOQUEO
            if (panelBloqueo != null) {

                desktop.remove(panelBloqueo);

                desktop.repaint();

                panelBloqueo = null;
            }
        }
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
        btnDesactivar = new javax.swing.JButton();
        btnActivar = new javax.swing.JButton();
        cboNumPagina = new javax.swing.JComboBox<>();
        cboTotalPorPagina = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        btnVolver = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEquipoIndividual = new javax.swing.JButton();
        btnCaracteristicas = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        btnGuardar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        txtId = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        cboEstado = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        txtCantidad = new javax.swing.JTextField();
        cboDescripcion = new javax.swing.JComboBox<>();
        jPanel3 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();

        setTitle("EQUIPOS");
        setBackground(new java.awt.Color(255, 255, 255));

        tabGeneral.setBackground(new java.awt.Color(193, 204, 231));
        tabGeneral.setForeground(new java.awt.Color(19, 36, 86));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(19, 36, 86));
        jLabel1.setText("Nombre:");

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

        btnNuevo.setBackground(new java.awt.Color(43, 182, 89));
        btnNuevo.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnNuevo.setForeground(new java.awt.Color(255, 255, 255));
        btnNuevo.setText("Nuevo");
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });

        btnEditar.setBackground(new java.awt.Color(255, 204, 51));
        btnEditar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnEditar.setForeground(new java.awt.Color(255, 255, 255));
        btnEditar.setText("Editar");
        btnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarActionPerformed(evt);
            }
        });

        btnDesactivar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnDesactivar.setForeground(new java.awt.Color(204, 0, 0));
        btnDesactivar.setText("Desactivar");
        btnDesactivar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDesactivarActionPerformed(evt);
            }
        });

        btnActivar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnActivar.setForeground(new java.awt.Color(0, 204, 0));
        btnActivar.setText("Activar");
        btnActivar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActivarActionPerformed(evt);
            }
        });

        cboNumPagina.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboNumPaginaActionPerformed(evt);
            }
        });

        cboTotalPorPagina.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        cboTotalPorPagina.setForeground(new java.awt.Color(19, 36, 86));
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

        btnEquipoIndividual.setBackground(new java.awt.Color(255, 100, 0));
        btnEquipoIndividual.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnEquipoIndividual.setForeground(new java.awt.Color(255, 255, 255));
        btnEquipoIndividual.setText("Ver Info");
        btnEquipoIndividual.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEquipoIndividualActionPerformed(evt);
            }
        });

        btnCaracteristicas.setBackground(new java.awt.Color(193, 204, 231));
        btnCaracteristicas.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCaracteristicas.setForeground(new java.awt.Color(19, 36, 86));
        btnCaracteristicas.setText("Caracteristicas Equipos");
        btnCaracteristicas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCaracteristicasActionPerformed(evt);
            }
        });

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c14.png"))); // NOI18N

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c15.png"))); // NOI18N

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c16.png"))); // NOI18N

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c34.png"))); // NOI18N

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
                                .addComponent(cboNumPagina, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(btnActivar, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnDesactivar)))
                        .addGap(115, 115, 115)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTotalRegistros, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel11)
                                .addGap(35, 35, 35)
                                .addComponent(cboTotalPorPagina, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap(132, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel6)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(btnCaracteristicas, javax.swing.GroupLayout.Alignment.LEADING))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel8)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(jLabel9)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnEquipoIndividual)))
                        .addGap(30, 30, 30))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(btnActualizar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnVolver)
                        .addContainerGap())))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel1)
                        .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnBuscar)
                        .addComponent(btnNuevo)
                        .addComponent(btnEditar)
                        .addComponent(jLabel6)
                        .addComponent(jLabel7)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 25, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnEquipoIndividual)
                            .addComponent(jLabel9))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCaracteristicas)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 394, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboNumPagina, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboTotalPorPagina, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10)
                    .addComponent(jLabel11))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnDesactivar)
                    .addComponent(lblTotalRegistros, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActivar))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnVolver)
                    .addComponent(btnActualizar))
                .addContainerGap(13, Short.MAX_VALUE))
        );

        tabGeneral.addTab("Lista", jPanel1);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(19, 36, 86));
        jLabel2.setText("Nombre:");

        txtNombre.setBackground(new java.awt.Color(193, 204, 231));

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

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(19, 36, 86));
        jLabel12.setText("Tipo:");

        cboEstado.setBackground(new java.awt.Color(193, 204, 231));
        cboEstado.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        cboEstado.setForeground(new java.awt.Color(19, 36, 86));
        cboEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "DISPONIBLE", "INACTIVO" }));
        cboEstado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboEstadoActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(19, 36, 86));
        jLabel3.setText("Cantidad:");

        txtCantidad.setBackground(new java.awt.Color(193, 204, 231));

        cboDescripcion.setBackground(new java.awt.Color(193, 204, 231));
        cboDescripcion.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        cboDescripcion.setForeground(new java.awt.Color(19, 36, 86));
        cboDescripcion.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Portatil", "Escritorio" }));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnGuardar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCancelar))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel12)
                            .addComponent(jLabel3))
                        .addGap(30, 30, 30)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 376, Short.MAX_VALUE)
                                .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cboDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cboEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addGap(17, 17, 17))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(cboDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(cboEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(128, 128, 128)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardar)
                    .addComponent(btnCancelar))
                .addGap(17, 17, 17))
        );

        tabGeneral.addTab("Configuracion", jPanel2);

        jPanel3.setBackground(new java.awt.Color(19, 36, 86));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c33.png"))); // NOI18N

        jLabel5.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("GESTIÓN DE EQUIPOS");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel4)
                .addGap(26, 26, 26)
                .addComponent(jLabel5)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel4))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jLabel5)))
                .addContainerGap(17, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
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

    // Evento botón nuevo
    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        tabGeneral.setEnabledAt(0, false); // Desactiva lista
        tabGeneral.setEnabledAt(1, true); // Activa configuración
        tabGeneral.setSelectedIndex(1); // Cambia pestaña
        this.accion = "guardar"; // Acción guardar
        btnGuardar.setText("Guardar"); // Texto botón
    }//GEN-LAST:event_btnNuevoActionPerformed

    // Evento botón editar
    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        // Verifica selección de una fila
        if (tablaListado.getSelectedRowCount() == 1) {

            // Obtiene datos de la tabla
            String id = String.valueOf(tablaListado.getValueAt(tablaListado.getSelectedRow(), 0));
            String nombre = String.valueOf(tablaListado.getValueAt(tablaListado.getSelectedRow(), 1));
            String descripcion = String.valueOf(tablaListado.getValueAt(tablaListado.getSelectedRow(), 2));
            String estado = String.valueOf(tablaListado.getValueAt(tablaListado.getSelectedRow(), 3));
            String cantidad = String.valueOf(tablaListado.getValueAt(tablaListado.getSelectedRow(), 4));
            String cantidadInicial = String.valueOf(tablaListado.getValueAt(tablaListado.getSelectedRow(), 5));

            // Asigna valores a campos
            txtId.setText(id);
            txtNombre.setText(nombre);
            cboDescripcion.getSelectedItem();
            cboEstado.setSelectedItem(estado);
            txtCantidad.setText(cantidad);

            // Cambia a pestaña configuración
            tabGeneral.setSelectedIndex(1);

        } else {
            this.mensajeError("Seleccione 1 registro para editar.");
        }
    }//GEN-LAST:event_btnEditarActionPerformed

    // Evento desactivar
    private void btnDesactivarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDesactivarActionPerformed
        // Verifica selección
        if (tablaListado.getSelectedRowCount() == 1) {

            String id = String.valueOf(tablaListado.getValueAt(tablaListado.getSelectedRow(), 0));
            String nombre = String.valueOf(tablaListado.getValueAt(tablaListado.getSelectedRow(), 2));

            // Personaliza botones
            UIManager.put("OptionPane.yesButtonText", "Sí");
            UIManager.put("OptionPane.noButtonText", "No");

            // Confirmación
            if (JOptionPane.showConfirmDialog(this, "¿Deseas desactivar el equipo: " + nombre + "?", "Desactivar", JOptionPane.YES_NO_OPTION) == 0) {

                // Ejecuta desactivación
                if (this.CON.desactivar(Integer.parseInt(id))) {
                    this.listar("", false);
                }
            }
        } else {
            mensajeError("Seleccione un registro para desactivar.");
        }
    }//GEN-LAST:event_btnDesactivarActionPerformed

    // Evento activar
    private void btnActivarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActivarActionPerformed
        if (tablaListado.getSelectedRowCount() == 1) {
            String id = String.valueOf(tablaListado.getValueAt(tablaListado.getSelectedRow(), 0));
            String nombre = String.valueOf(tablaListado.getValueAt(tablaListado.getSelectedRow(), 2));

            UIManager.put("OptionPane.yesButtonText", "Sí");
            UIManager.put("OptionPane.noButtonText", "No");

            if (JOptionPane.showConfirmDialog(this, "¿Deseas activar el equipo: " + nombre + "?", "Activar", JOptionPane.YES_NO_OPTION) == 0) {
                if (this.CON.activar(Integer.parseInt(id))) {
                    this.listar("", false);
                }
            }
        } else {
            mensajeError("Seleccione un registro para activar.");
        }
    }//GEN-LAST:event_btnActivarActionPerformed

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

    private void btnEquipoIndividualActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEquipoIndividualActionPerformed

        int fila = tablaListado.getSelectedRow();

        if (fila == -1) {

            this.mensajeError("Seleccione un equipo primero.");

            return;
        }

        int idEquipo = Integer.parseInt(
                tablaListado.getValueAt(fila, 0).toString()
        );

        if (frmequipoindividual == null) {

            java.awt.Window ventanaPadre
                    = javax.swing.SwingUtilities.getWindowAncestor(this);

            frmequipoindividual = new FrmEquipoIndividual(
                    (java.awt.Frame) ventanaPadre,
                    true,
                    idEquipo
            );

            frmequipoindividual.setLocationRelativeTo(this);

            frmequipoindividual.addWindowListener(new java.awt.event.WindowAdapter() {

                @Override
                public void windowClosed(java.awt.event.WindowEvent e) {

                    frmequipoindividual = null;
                }
            });

            frmequipoindividual.setVisible(true);
        }
    }//GEN-LAST:event_btnEquipoIndividualActionPerformed

    // Evento botón cancelar
    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        this.limpiar(); // Limpia campos
        tabGeneral.setEnabledAt(1, false); // Desactiva configuración
        tabGeneral.setEnabledAt(0, true); // Activa lista
        tabGeneral.setSelectedIndex(0); // Cambia a lista
    }//GEN-LAST:event_btnCancelarActionPerformed

    // Evento botón guardar
    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        if (txtNombre.getText().length() == 0
                || txtNombre.getText().length() > 100) {

            JOptionPane.showMessageDialog(
                    this,
                    "Debes ingresar un nombre y que no sea mayor a 100 caracteres.",
                    "Sistema",
                    JOptionPane.WARNING_MESSAGE
            );

            txtNombre.requestFocus();

            return;
        }

        int cantidad;

        // Validación de número entero
        try {

            cantidad = Integer.parseInt(
                    txtCantidad.getText()
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "La cantidad debe ser un número entero.",
                    "Sistema",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        // VALIDAR SI YA EXISTE
        boolean yaExiste = CON.existe(
                txtNombre.getText()
        );

        String resp;

        // INSERTAR
        if (txtId.getText().isEmpty()) {

            resp = this.CON.insertar(
                    txtNombre.getText(),
                    (String) cboDescripcion.getSelectedItem(),
                    (String) cboEstado.getSelectedItem(),
                    cantidad
            );

        } else {

            // ACTUALIZAR
            int id = Integer.parseInt(
                    txtId.getText()
            );

            int cantidadInicial = Integer.parseInt(
                    tablaListado.getValueAt(
                            tablaListado.getSelectedRow(),
                            5
                    ).toString()
            );

            resp = this.CON.actualizar(
                    id,
                    txtNombre.getText(),
                    (String) cboDescripcion.getSelectedItem(),
                    (String) cboEstado.getSelectedItem(),
                    cantidad,
                    cantidadInicial
            );
        }

        // RESULTADO
        if (resp.equals("OK")) {

            this.limpiar();

            this.listar("", false);

            tabGeneral.setSelectedIndex(0);

            // SOLO SI ES NUEVO
            if (!yaExiste
                    && txtId.getText().isEmpty()) {

                mensajeOk(
                        "Equipo registrado correctamente.\n\n"
                        + "Ahora debe registrar las "
                        + "especificaciones del equipo."
                );

                // ACTIVAR OBLIGACIÓN
                obligarCaracteristicas = true;

                java.awt.Window ventana
                        = javax.swing.SwingUtilities.getWindowAncestor(this);

                if (ventana instanceof FrmPrincipal) {

                    ((FrmPrincipal) ventana)
                            .bloquearInterfaz(false);
                }

                // TRAER ESTE FRAME AL FRENTE
                try {

                    this.setSelected(true);

                } catch (java.beans.PropertyVetoException e) {
                }
                // BLOQUEAR TODO EL SISTEMA
                bloquearAplicacion(false);

                // RESALTAR BOTON
                btnCaracteristicas.setBackground(
                        java.awt.Color.YELLOW
                );

                btnCaracteristicas.setForeground(
                        java.awt.Color.BLACK
                );

                // BLOQUEAR TODO EL SISTEMA
                bloquearSistema(
                        this.getContentPane(),
                        false
                );

// BLOQUEAR PESTAÑA CONFIG
                tabGeneral.setEnabledAt(1, false);

            } else {

                mensajeOk(
                        "Registrado correctamente"
                );
            }

        } else {

            mensajeError(resp);
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    // Evento estado (sin uso)
    private void cboEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboEstadoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboEstadoActionPerformed

    private void btnCaracteristicasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCaracteristicasActionPerformed

        if (frmcaracteristicasequipos == null) {

            java.awt.Window ventanaPadre
                    = javax.swing.SwingUtilities.getWindowAncestor(this);

            frmcaracteristicasequipos
                    = new FrmCaracteristicasEquipo(
                            (java.awt.Frame) ventanaPadre
                    );

            frmcaracteristicasequipos.setLocationRelativeTo(this);

            // BLOQUEAR TODO EL SISTEMA
            java.awt.Window ventana
                    = javax.swing.SwingUtilities.getWindowAncestor(this);

            if (ventana instanceof FrmPrincipal) {

                ((FrmPrincipal) ventana)
                        .bloquearInterfaz(false);
            }

            bloquearAplicacion(false);

            bloquearSistema(
                    this.getContentPane(),
                    false
            );

            // DEJAR ESTE BOTÓN ACTIVO
            btnCaracteristicas.setEnabled(true);

            frmcaracteristicasequipos.addWindowListener(
                    new java.awt.event.WindowAdapter() {

                @Override
                public void windowClosing(
                        java.awt.event.WindowEvent e
                ) {

                    // VALIDAR SI FALTAN REGISTROS
                    if (!FrmEquipo.caracteristicasCompletadas) {


                        frmcaracteristicasequipos.setDefaultCloseOperation(
                                javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE
                        );

                        return;
                    }

                    frmcaracteristicasequipos.setDefaultCloseOperation(
                            javax.swing.WindowConstants.DISPOSE_ON_CLOSE
                    );
                }

                @Override
                public void windowClosed(
                        java.awt.event.WindowEvent e
                ) {

                    frmcaracteristicasequipos = null;

                    // RESTAURAR TODO
                    java.awt.Window ventana
                            = javax.swing.SwingUtilities
                                    .getWindowAncestor(
                                            FrmEquipo.this
                                    );

                    if (ventana instanceof FrmPrincipal) {

                        ((FrmPrincipal) ventana)
                                .bloquearInterfaz(true);
                    }

                    bloquearAplicacion(true);

                    bloquearSistema(
                            FrmEquipo.this.getContentPane(),
                            true
                    );

                    btnCaracteristicas.setBackground(null);

                    btnCaracteristicas.setForeground(null);

                    // DESACTIVAR OBLIGACIÓN
                    if (FrmEquipo.caracteristicasCompletadas) {

                        FrmEquipo.obligarCaracteristicas = false;
                    }
                }
            });

            // ELIMINA ESTA LINEA:
            // FrmEquipo.caracteristicasCompletadas = false;
            frmcaracteristicasequipos.setVisible(true);

        } else {

            mensajeError(
                    "Ya hay una ventana de características abierta."
            );
        }
    }//GEN-LAST:event_btnCaracteristicasActionPerformed

    // Muestra mensaje de error
    private void mensajeError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Sistema", JOptionPane.ERROR_MESSAGE);
    }

    // Muestra mensaje de éxito
    private void mensajeOk(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Sistema", JOptionPane.INFORMATION_MESSAGE);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActivar;
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnCaracteristicas;
    private javax.swing.JButton btnDesactivar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEquipoIndividual;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btnVolver;
    private javax.swing.JComboBox<String> cboDescripcion;
    private javax.swing.JComboBox<String> cboEstado;
    private javax.swing.JComboBox<String> cboNumPagina;
    private javax.swing.JComboBox<String> cboTotalPorPagina;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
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
    private javax.swing.JLabel lblTotalRegistros;
    private javax.swing.JTabbedPane tabGeneral;
    private javax.swing.JTable tablaListado;
    private javax.swing.JTextField txtBuscar;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
