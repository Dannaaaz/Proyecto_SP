package gui;

// Importa contenedor para interfaces internas
import javax.swing.JDesktopPane;
import negocio.Sesion;

public class FrmTecnologia extends javax.swing.JFrame {

    private FrmEquipo frmEquipo;
    private FrmUsuarios frmUsuarios;
    private FrmPrestamo frmPrestamo;
    private FrmMantenimiento frmMantenimiento;
    private FrmEmpleados frmEmpleados;
    private FrmMulta frmMulta;

    // Panel de escritorio para manejar múltiples ventanas internas
    private JDesktopPane desktopPane;

    // Constructor
    public FrmTecnologia() {
        initComponents(); // Inicializa componentes gráficos
        desktopPane = new JDesktopPane(); // Crea el panel de escritorio

        this.add(desktopPane); // Agrega el panel al frame
        this.setExtendedState(MAXIMIZED_BOTH);
        setLocationRelativeTo(null); // Centra la ventana
        setTitle("Sistema de Gestión de Equipos"); // Título del sistema
        lblUsuarioActivo.setText(Sesion.nombre);
        lblRol.setText(Sesion.tipoUsuario);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTextField1 = new javax.swing.JTextField();
        jDesktopPane1 = new javax.swing.JDesktopPane();
        btnEquipos = new javax.swing.JButton();
        btnCerrarSesion = new javax.swing.JButton();
        btnMantenimiento = new javax.swing.JButton();
        lblUsuarioActivo = new javax.swing.JLabel();
        lblRol = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        btnMulta = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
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

        btnEquipos.setBackground(new java.awt.Color(193, 204, 231));
        btnEquipos.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnEquipos.setForeground(new java.awt.Color(19, 36, 86));
        btnEquipos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c25.png"))); // NOI18N
        btnEquipos.setText("EQUIPOS");
        btnEquipos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEquiposActionPerformed(evt);
            }
        });

        btnCerrarSesion.setBackground(new java.awt.Color(176, 38, 38));
        btnCerrarSesion.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCerrarSesion.setText("CERRAR SESION");
        btnCerrarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarSesionActionPerformed(evt);
            }
        });

        btnMantenimiento.setBackground(new java.awt.Color(193, 204, 231));
        btnMantenimiento.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnMantenimiento.setForeground(new java.awt.Color(19, 36, 86));
        btnMantenimiento.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c26.png"))); // NOI18N
        btnMantenimiento.setText("MANTENIMIENTO");
        btnMantenimiento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMantenimientoActionPerformed(evt);
            }
        });

        lblUsuarioActivo.setText("Usuario");

        lblRol.setText("Rol");

        jLabel2.setText("Usuario activo:");

        jLabel3.setText("Rol:");

        btnMulta.setBackground(new java.awt.Color(193, 204, 231));
        btnMulta.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnMulta.setForeground(new java.awt.Color(19, 36, 86));
        btnMulta.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c27.png"))); // NOI18N
        btnMulta.setText("MULTA");
        btnMulta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMultaActionPerformed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(19, 36, 86));
        jPanel1.setPreferredSize(new java.awt.Dimension(277, 50));

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("TECNOLOGIA");

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c24.png"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel4)
                .addGap(18, 18, 18)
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

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c5.png"))); // NOI18N

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c10.png"))); // NOI18N

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c22.png"))); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addComponent(jDesktopPane1)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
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
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addComponent(btnEquipos, javax.swing.GroupLayout.PREFERRED_SIZE, 393, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnMantenimiento, javax.swing.GroupLayout.PREFERRED_SIZE, 386, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnMulta, javax.swing.GroupLayout.PREFERRED_SIZE, 387, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 1190, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEquipos)
                    .addComponent(btnMantenimiento)
                    .addComponent(btnMulta))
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
    private javax.swing.JButton btnEquipos;
    private javax.swing.JButton btnMantenimiento;
    private javax.swing.JButton btnMulta;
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
