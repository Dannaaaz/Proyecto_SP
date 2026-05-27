package gui;

// Importa contenedor para interfaces internas
import javax.swing.JDesktopPane;
import negocio.Sesion;

public class FrmPrincipal extends javax.swing.JFrame {

    private FrmEquipo frmEquipo;
    private FrmUsuarios frmUsuarios;
    private FrmPrestamo frmPrestamo;
    private FrmMantenimiento frmMantenimiento;
    private FrmEmpleados frmEmpleados;
    private FrmMulta frmMulta;

    // Panel de escritorio para manejar múltiples ventanas internas
    private JDesktopPane desktopPane;

    // Constructor
    public FrmPrincipal() {
        initComponents(); // Inicializa componentes gráficos
        desktopPane = new JDesktopPane(); // Crea el panel de escritorio

        this.add(desktopPane); // Agrega el panel al frame
        this.setExtendedState(MAXIMIZED_BOTH);
        setLocationRelativeTo(null); // Centra la ventana
        setTitle("Sistema de Gestión de Equipos"); // Título del sistema
        lblUsuarioActivo.setText(Sesion.nombre);
        lblRol.setText(Sesion.tipoUsuario);
    }

    private void bloquearMovimiento(
            javax.swing.JInternalFrame frame,
            boolean bloquear
    ) {

        javax.swing.plaf.basic.BasicInternalFrameUI ui
                = (javax.swing.plaf.basic.BasicInternalFrameUI) frame.getUI();

        java.awt.Component northPane
                = ui.getNorthPane();

        if (bloquear) {

            for (java.awt.event.MouseMotionListener ml
                    : northPane.getMouseMotionListeners()) {

                northPane.removeMouseMotionListener(ml);
            }

            for (java.awt.event.MouseListener ml
                    : northPane.getMouseListeners()) {

                northPane.removeMouseListener(ml);
            }
        }
    }

    public void bloquearInterfaz(
            boolean estado
    ) {

        // BOTONES PRINCIPALES
        for (java.awt.Component c : getContentPane().getComponents()) {

            if (c == jDesktopPane1) {
                continue;
            }

            c.setEnabled(estado);
        }

        // INTERNAL FRAMES
        for (javax.swing.JInternalFrame frame
                : jDesktopPane1.getAllFrames()) {

            // FRMEQUIPO SIEMPRE ACTIVO
            if (frame instanceof FrmEquipo) {

                frame.setEnabled(true);

                bloquearComponentes(
                        frame.getContentPane(),
                        true
                );

                frame.setClosable(true);

                frame.setIconifiable(true);

                frame.setMaximizable(true);

                frame.setResizable(true);

                frame.setFocusable(true);

                frame.setRequestFocusEnabled(true);

                try {

                    frame.setSelected(true);

                    frame.toFront();

                } catch (java.beans.PropertyVetoException e) {
                }

            } else {

                frame.setEnabled(estado);

                bloquearComponentes(
                        frame.getContentPane(),
                        estado
                );

                frame.setClosable(estado);

                frame.setIconifiable(estado);

                frame.setMaximizable(estado);

                frame.setResizable(estado);

                frame.setFocusable(estado);

                frame.setRequestFocusEnabled(estado);

                bloquearMovimiento(frame, true);

                try {

                    frame.setSelected(false);

                } catch (java.beans.PropertyVetoException e) {
                }

                frame.toBack();
            }
        }
    }

    private void bloquearComponentes(
            java.awt.Container contenedor,
            boolean estado
    ) {

        for (java.awt.Component c
                : contenedor.getComponents()) {

            c.setEnabled(estado);

            if (c instanceof java.awt.Container) {

                bloquearComponentes(
                        (java.awt.Container) c,
                        estado
                );
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTextField1 = new javax.swing.JTextField();
        jDesktopPane1 = new javax.swing.JDesktopPane();
        btnRegistros = new javax.swing.JButton();
        btnEquipos = new javax.swing.JButton();
        btnPrestamo = new javax.swing.JButton();
        btnCerrarSesion = new javax.swing.JButton();
        btnEmpleados = new javax.swing.JButton();
        lblUsuarioActivo = new javax.swing.JLabel();
        lblRol = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        btnMulta = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        btnMantenimiento = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();

        jTextField1.setText("jTextField1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jDesktopPane1.setBackground(new java.awt.Color(242, 246, 255));

        javax.swing.GroupLayout jDesktopPane1Layout = new javax.swing.GroupLayout(jDesktopPane1);
        jDesktopPane1.setLayout(jDesktopPane1Layout);
        jDesktopPane1Layout.setHorizontalGroup(
            jDesktopPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jDesktopPane1Layout.setVerticalGroup(
            jDesktopPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 409, Short.MAX_VALUE)
        );

        btnRegistros.setBackground(new java.awt.Color(193, 204, 231));
        btnRegistros.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnRegistros.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c21.png"))); // NOI18N
        btnRegistros.setText("USUARIOS");
        btnRegistros.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrosActionPerformed(evt);
            }
        });

        btnEquipos.setBackground(new java.awt.Color(193, 204, 231));
        btnEquipos.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnEquipos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c25.png"))); // NOI18N
        btnEquipos.setText("EQUIPOS");
        btnEquipos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEquiposActionPerformed(evt);
            }
        });

        btnPrestamo.setBackground(new java.awt.Color(193, 204, 231));
        btnPrestamo.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnPrestamo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c23.png"))); // NOI18N
        btnPrestamo.setText("PRESTAMO");
        btnPrestamo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrestamoActionPerformed(evt);
            }
        });

        btnCerrarSesion.setBackground(new java.awt.Color(197, 47, 47));
        btnCerrarSesion.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCerrarSesion.setText("CERRAR SESION");
        btnCerrarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarSesionActionPerformed(evt);
            }
        });

        btnEmpleados.setBackground(new java.awt.Color(193, 204, 231));
        btnEmpleados.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnEmpleados.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c29.png"))); // NOI18N
        btnEmpleados.setText("EMPLEADOS");
        btnEmpleados.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEmpleadosActionPerformed(evt);
            }
        });

        lblUsuarioActivo.setText("Usuario");

        lblRol.setText("Rol");

        jLabel2.setText("Usuario activo:");

        jLabel3.setText("Rol:");

        btnMulta.setBackground(new java.awt.Color(193, 204, 231));
        btnMulta.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnMulta.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c27.png"))); // NOI18N
        btnMulta.setText("MULTA");
        btnMulta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMultaActionPerformed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(19, 36, 86));

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("ADMINISTRADORES");

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c28.png"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel4))
        );

        btnMantenimiento.setBackground(new java.awt.Color(193, 204, 231));
        btnMantenimiento.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnMantenimiento.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c26.png"))); // NOI18N
        btnMantenimiento.setText("MANTENIMIENTO");
        btnMantenimiento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMantenimientoActionPerformed(evt);
            }
        });

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c5.png"))); // NOI18N

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c10.png"))); // NOI18N

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c22.png"))); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jDesktopPane1)
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnCerrarSesion)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblUsuarioActivo)
                        .addGap(88, 88, 88)
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblRol)
                        .addGap(102, 102, 102))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btnRegistros, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEquipos, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnPrestamo, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnMantenimiento, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnMulta, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 24, Short.MAX_VALUE)
                        .addComponent(btnEmpleados, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegistros)
                    .addComponent(btnEquipos)
                    .addComponent(btnPrestamo)
                    .addComponent(btnEmpleados)
                    .addComponent(btnMulta)
                    .addComponent(btnMantenimiento))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jDesktopPane1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCerrarSesion)
                    .addComponent(jLabel2)
                    .addComponent(lblUsuarioActivo)
                    .addComponent(jLabel3)
                    .addComponent(lblRol)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarSesionActionPerformed
        // Se crea una nueva instancia del formulario de inicio de administrador
        FrmInicioAdmin inicio = new FrmInicioAdmin();

        // Se hace visible la ventana de inicio
        inicio.setVisible(true);

        // Se cierra la ventana actual (FrmPrincipal)
        this.dispose();

    }//GEN-LAST:event_btnCerrarSesionActionPerformed

    private void btnRegistrosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrosActionPerformed
        try {

            if (frmUsuarios == null || frmUsuarios.isClosed()) {

                frmUsuarios = new FrmUsuarios();

                jDesktopPane1.add(frmUsuarios);

                frmUsuarios.setVisible(true);
            }

            frmUsuarios.toFront();
            frmUsuarios.setSelected(true);

        } catch (Exception e) {

        }

    }//GEN-LAST:event_btnRegistrosActionPerformed

    private void btnEquiposActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEquiposActionPerformed

        try {

            if (frmEquipo == null || frmEquipo.isClosed()) {

                frmEquipo = new FrmEquipo();

                jDesktopPane1.add(frmEquipo);

                frmEquipo.setVisible(true);
            }

            frmEquipo.toFront();
            frmEquipo.setSelected(true);

        } catch (Exception e) {

        }


    }//GEN-LAST:event_btnEquiposActionPerformed


    private void btnPrestamoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrestamoActionPerformed
        try {

            if (frmPrestamo == null || frmPrestamo.isClosed()) {

                frmPrestamo = new FrmPrestamo();

                jDesktopPane1.add(frmPrestamo);

                frmPrestamo.setVisible(true);
            }

            frmPrestamo.toFront();
            frmPrestamo.setSelected(true);

        } catch (Exception e) {

        }
    }//GEN-LAST:event_btnPrestamoActionPerformed

    private void btnMantenimientoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMantenimientoActionPerformed
        try {

            if (frmMantenimiento == null || frmMantenimiento.isClosed()) {

                frmMantenimiento = new FrmMantenimiento();

                jDesktopPane1.add(frmMantenimiento);

                frmMantenimiento.setVisible(true);
            }

            frmMantenimiento.toFront();
            frmMantenimiento.setSelected(true);

        } catch (Exception e) {

        }

    }//GEN-LAST:event_btnMantenimientoActionPerformed

    private void btnEmpleadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEmpleadosActionPerformed
        try {

            if (frmEmpleados == null || frmEmpleados.isClosed()) {

                frmEmpleados = new FrmEmpleados();

                jDesktopPane1.add(frmEmpleados);

                frmEmpleados.setVisible(true);
            }

            frmEmpleados.toFront();
            frmEmpleados.setSelected(true);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnEmpleadosActionPerformed

    private void btnMultaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMultaActionPerformed
        try {

            if (frmMulta == null || frmMulta.isClosed()) {

                frmMulta = new FrmMulta();

                jDesktopPane1.add(frmMulta);

                frmMulta.setVisible(true);
            }

            frmMulta.toFront();
            frmMulta.setSelected(true);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnMultaActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrarSesion;
    private javax.swing.JButton btnEmpleados;
    private javax.swing.JButton btnEquipos;
    private javax.swing.JButton btnMantenimiento;
    private javax.swing.JButton btnMulta;
    private javax.swing.JButton btnPrestamo;
    private javax.swing.JButton btnRegistros;
    private javax.swing.JDesktopPane jDesktopPane1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JLabel lblRol;
    private javax.swing.JLabel lblUsuarioActivo;
    // End of variables declaration//GEN-END:variables
}
