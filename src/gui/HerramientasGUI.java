package gui;

import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import javax.swing.AbstractButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.UIManager;
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;
import javax.swing.plaf.ColorUIResource;
import javax.swing.plaf.basic.BasicInternalFrameUI;

public class HerramientasGUI {

    public static void optimizarVentana(JInternalFrame frame) {

        // --- EL TRUCO PARA NIMBUS ---
        // Forzamos a que el color "Inactivo" sea una propiedad constante en el sistema
        Color colorResaltado = Color.BLACK;
        UIManager.put("InternalFrame.inactiveTitleForeground", new ColorUIResource(colorResaltado));
        UIManager.put("InternalFrame.activeTitleForeground", new ColorUIResource(colorResaltado));
        // Específico para el texto del icono minimizado en Nimbus
        UIManager.put("nimbusDisabledText", new ColorUIResource(colorResaltado));

        // 1. Ajuste de tamaño del icono
        frame.getDesktopIcon().setPreferredSize(new Dimension(250, 30));

        // 2. Ocultar menú de sistema (ventana abierta)
        BasicInternalFrameUI ui = (BasicInternalFrameUI) frame.getUI();
        Container northPane = ui.getNorthPane();
        if (northPane != null) {
            for (Component c : northPane.getComponents()) {
                if (c instanceof javax.swing.JButton) {
                    javax.swing.JButton btn = (javax.swing.JButton) c;
                    String toolTip = btn.getToolTipText();
                    if (toolTip == null || toolTip.isEmpty()) {
                        btn.setVisible(false);
                        btn.setPreferredSize(new Dimension(0, 0));
                    }
                }
            }
        }

        // 3. Bloquear movimientos
        for (java.awt.event.MouseMotionListener ml : frame.getDesktopIcon().getMouseMotionListeners()) {
            frame.getDesktopIcon().removeMouseMotionListener(ml);
        }

        // 4. Forzar el color en cada cambio de estado
        frame.addInternalFrameListener(new InternalFrameAdapter() {
            @Override
            public void internalFrameIconified(InternalFrameEvent e) {
                cambiarVisibilidadBotones(frame.getDesktopIcon(), false);
                // Forzado manual redundante
                aplicarColorSiempre(frame.getDesktopIcon(), Color.BLACK);
            }

            @Override
            public void internalFrameDeiconified(InternalFrameEvent e) {
                frame.setMaximizable(true);
                cambiarVisibilidadBotones(frame.getDesktopIcon(), true);
            }
        });

        if (northPane != null) {
            for (Component c : northPane.getComponents()) {
                if (c instanceof javax.swing.JButton) {
                    javax.swing.JButton btn = (javax.swing.JButton) c;
                    String toolTip = btn.getToolTipText();

                    // Verificamos que sea uno de los botones de control (Min, Max, Close)
                    if (toolTip != null && !toolTip.isEmpty()) {
                        // Aquí defines el largo (ej. 45) y el alto (ej. 25)
                        btn.setPreferredSize(new Dimension(33, 15));
                        btn.setMinimumSize(new Dimension(33, 15));
                        btn.setMaximumSize(new Dimension(33, 15));
                    }
                }
            }
            // Avisar al panel que se reacomode con los nuevos tamaños
            northPane.revalidate();
            northPane.repaint();
        }

        // Aplicación inicial
        aplicarColorSiempre(frame.getDesktopIcon(), Color.BLACK);

        frame.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentMoved(java.awt.event.ComponentEvent e) {
                Container desktop = frame.getDesktopPane();
                if (desktop != null) {
                    int x = frame.getX();
                    int y = frame.getY();
                    int w = frame.getWidth();
                    int h = frame.getHeight();

                    // Calculamos el límite (permitir que se asome solo la mitad)
                    int limiteX = desktop.getWidth() - (w / 2);
                    int limiteY = desktop.getHeight() - (h / 2);

                    boolean corregir = false;

                    // Limite Izquierdo (no permitir que se pierda a la izquierda)
                    if (x < -(w / 2)) {
                        x = -(w / 2);
                        corregir = true;
                    }
                    // Limite Derecho
                    if (x > limiteX) {
                        x = limiteX;
                        corregir = true;
                    }
                    // Limite Superior
                    if (y < 0) { // Usualmente arriba no queremos que se pierda nada del titulo
                        y = 0;
                        corregir = true;
                    }
                    // Limite Inferior
                    if (y > limiteY) {
                        y = limiteY;
                        corregir = true;
                    }

                    if (corregir) {
                        frame.setLocation(x, y);
                    }
                }
            }
        });
    }

    private static void aplicarColorSiempre(Container contenedor, Color color) {
        if (contenedor == null) {
            return;
        }
        for (Component c : contenedor.getComponents()) {
            if (c instanceof JLabel) {
                c.setForeground(color);
                // Esto rompe la herencia de Nimbus
                c.setBackground(color);
            } else if (c instanceof Container) {
                aplicarColorSiempre((Container) c, color);
            }
        }
    }

    private static void cambiarVisibilidadBotones(Container contenedor, boolean visible) {
        if (contenedor == null) {
            return;
        }
        for (Component c : contenedor.getComponents()) {
            if (c instanceof AbstractButton) {
                AbstractButton boton = (AbstractButton) c;
                String toolTip = boton.getToolTipText();
                String nombreClase = c.getClass().getName();

                // 1. FORZAMOS EL TAMAÑO (33x15) para los botones que SI deben verse
                // Esto afecta al botón de Cerrar y Restaurar del icono minimizado
                if (toolTip != null && !toolTip.isEmpty()) {
                    Dimension tamanoBotones = new Dimension(23, 15);
                    boton.setPreferredSize(tamanoBotones);
                    boton.setMinimumSize(tamanoBotones);
                    boton.setMaximumSize(tamanoBotones);
                }

                // 2. Tu lógica original de visibilidad
                boolean esMaximizar = toolTip != null && (toolTip.equalsIgnoreCase("Maximize") || toolTip.equalsIgnoreCase("Maximizar"));
                boolean esMenu = (toolTip == null || toolTip.isEmpty()) && nombreClase.contains("Button");

                if (esMaximizar || esMenu) {
                    c.setVisible(visible);
                    c.setEnabled(visible);
                    // Si no es visible, tamaño 0 para que no estorbe
                    c.setPreferredSize(visible ? null : new Dimension(0, 0));
                }

            } else if (c instanceof Container) {
                cambiarVisibilidadBotones((Container) c, visible);
            }
        }
        // Obligamos al icono a refrescarse con los nuevos tamaños
        contenedor.revalidate();
        contenedor.repaint();
    }
}
