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
        jLabel1 = new javax.swing.JLabel();
        btnEquipos = new javax.swing.JButton();
        btnCerrarSesion = new javax.swing.JButton();
        btnMantenimiento = new javax.swing.JButton();
        lblUsuarioActivo = new javax.swing.JLabel();
        lblRol = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        btnMulta = new javax.swing.JButton();

        jTextField1.setText("jTextField1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jDesktopPane1.setBackground(new java.awt.Color(204, 204, 204));

        javax.swing.GroupLayout jDesktopPane1Layout = new javax.swing.GroupLayout(jDesktopPane1);
        jDesktopPane1.setLayout(jDesktopPane1Layout);
        jDesktopPane1Layout.setHorizontalGroup(
            jDesktopPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jDesktopPane1Layout.setVerticalGroup(
            jDesktopPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 431, Short.MAX_VALUE)
        );

        jLabel1.setFont(new java.awt.Font("Calisto MT", 1, 18)); // NOI18N
        jLabel1.setText("TECNOLOGIA");

        btnEquipos.setBackground(new java.awt.Color(175, 206, 227));
        btnEquipos.setFont(new java.awt.Font("Calisto MT", 0, 12)); // NOI18N
        btnEquipos.setForeground(new java.awt.Color(0, 0, 0));
        btnEquipos.setText("EQUIPOS");
        btnEquipos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEquiposActionPerformed(evt);
            }
        });

        btnCerrarSesion.setBackground(new java.awt.Color(176, 38, 38));
        btnCerrarSesion.setFont(new java.awt.Font("Calisto MT", 0, 12)); // NOI18N
        btnCerrarSesion.setForeground(new java.awt.Color(0, 0, 0));
        btnCerrarSesion.setText("CERRAR SESION");
        btnCerrarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarSesionActionPerformed(evt);
            }
        });

        btnMantenimiento.setBackground(new java.awt.Color(175, 206, 227));
        btnMantenimiento.setFont(new java.awt.Font("Calisto MT", 0, 12)); // NOI18N
        btnMantenimiento.setForeground(new java.awt.Color(0, 0, 0));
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

        btnMulta.setBackground(new java.awt.Color(175, 206, 227));
        btnMulta.setFont(new java.awt.Font("Calisto MT", 0, 12)); // NOI18N
        btnMulta.setForeground(new java.awt.Color(0, 0, 0));
        btnMulta.setText("MULTA");
        btnMulta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMultaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnEquipos, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnMantenimiento)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnMulta, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jLabel1)))
                .addContainerGap(758, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jDesktopPane1)
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnCerrarSesion)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblUsuarioActivo)
                        .addGap(131, 131, 131)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblRol)
                        .addGap(102, 102, 102))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel1)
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
                    .addComponent(lblRol))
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
    private javax.swing.JTextField jTextField1;
    private javax.swing.JLabel lblRol;
    private javax.swing.JLabel lblUsuarioActivo;
    // End of variables declaration//GEN-END:variables
}
