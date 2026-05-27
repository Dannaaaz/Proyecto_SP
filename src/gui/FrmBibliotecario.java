package gui;

// Importa contenedor para interfaces internas
import javax.swing.JDesktopPane;
import negocio.Sesion;

public class FrmBibliotecario extends javax.swing.JFrame {

    private FrmEquipo frmEquipo;
    private FrmUsuarios frmUsuarios;
    private FrmPrestamo frmPrestamo;
    private FrmMantenimiento frmMantenimiento;
    private FrmEmpleados frmEmpleados;
    private FrmMulta frmMulta;

    // Panel de escritorio para manejar múltiples ventanas internas
    private JDesktopPane desktopPane;

    // Constructor
    public FrmBibliotecario() {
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
        btnRegistros = new javax.swing.JButton();
        btnPrestamo = new javax.swing.JButton();
        btnCerrarSesion = new javax.swing.JButton();
        lblUsuarioActivo = new javax.swing.JLabel();
        lblRol = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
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
            .addGap(0, 413, Short.MAX_VALUE)
        );

        btnRegistros.setBackground(new java.awt.Color(193, 204, 231));
        btnRegistros.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnRegistros.setForeground(new java.awt.Color(19, 36, 86));
        btnRegistros.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c21.png"))); // NOI18N
        btnRegistros.setText("USUARIOS");
        btnRegistros.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrosActionPerformed(evt);
            }
        });

        btnPrestamo.setBackground(new java.awt.Color(193, 204, 231));
        btnPrestamo.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnPrestamo.setForeground(new java.awt.Color(19, 36, 86));
        btnPrestamo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c23.png"))); // NOI18N
        btnPrestamo.setText("PRESTAMO");
        btnPrestamo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrestamoActionPerformed(evt);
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

        lblUsuarioActivo.setText("Usuario");

        lblRol.setText("Rol");

        jLabel2.setText("Usuario activo:");

        jLabel3.setText("Rol:");

        jPanel1.setBackground(new java.awt.Color(19, 36, 86));

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("BIBLIOTECARIO");

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c20.png"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addComponent(jLabel4)
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel4)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c10.png"))); // NOI18N

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c22.png"))); // NOI18N

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/c5.png"))); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jDesktopPane1)
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnCerrarSesion)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblUsuarioActivo)
                        .addGap(88, 88, 88)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblRol)
                        .addGap(102, 102, 102))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnRegistros, javax.swing.GroupLayout.PREFERRED_SIZE, 589, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnPrestamo, javax.swing.GroupLayout.PREFERRED_SIZE, 587, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnPrestamo)
                    .addComponent(btnRegistros))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jDesktopPane1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnCerrarSesion)
                        .addComponent(jLabel2)
                        .addComponent(lblUsuarioActivo)
                        .addComponent(jLabel3)
                        .addComponent(lblRol)
                        .addComponent(jLabel6)
                        .addComponent(jLabel7)))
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


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrarSesion;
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
