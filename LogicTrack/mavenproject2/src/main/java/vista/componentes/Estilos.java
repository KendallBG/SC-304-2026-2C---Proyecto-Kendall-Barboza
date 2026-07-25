package vista.componentes;

import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.UIManager;

/**
 * Configuración visual general de LogiTrack.
 *
 * @author Kendall Barboza
 */
public final class Estilos {

    public static final Color COLOR_PRIMARIO
            = new Color(24, 66, 112);

    public static final Color COLOR_SECUNDARIO
            = new Color(39, 91, 150);

    public static final Color COLOR_FONDO
            = new Color(242, 245, 249);

    public static final Color COLOR_BLANCO
            = Color.WHITE;

    public static final Color COLOR_TEXTO
            = new Color(35, 42, 52);

    public static final Font FUENTE_TITULO
            = new Font("Segoe UI", Font.BOLD, 26);

    public static final Font FUENTE_SUBTITULO
            = new Font("Segoe UI", Font.BOLD, 18);

    public static final Font FUENTE_NORMAL
            = new Font("Segoe UI", Font.PLAIN, 14);

    public static final Font FUENTE_BOTON
            = new Font("Segoe UI", Font.BOLD, 15);

    private Estilos() {
    }

    public static void aplicarLookAndFeel() {
        try {
            UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName()
            );
        } catch (Exception excepcion) {
            System.err.println(
                    "No se pudo aplicar el estilo del sistema: "
                    + excepcion.getMessage()
            );
        }
    }

    public static void configurarBotonPrincipal(JButton boton) {
        boton.setFont(FUENTE_BOTON);
        boton.setForeground(Color.BLACK);
        boton.setBackground(new Color(173, 216, 230));
        boton.setFocusPainted(false);
        boton.setOpaque(true);
        boton.setContentAreaFilled(true);
        boton.setBorderPainted(true);
        boton.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(COLOR_PRIMARIO, 2),
                        BorderFactory.createEmptyBorder(12, 20, 12, 20)
                )
        );
    }

    public static void configurarBotonSecundario(JButton boton) {
        boton.setFont(FUENTE_BOTON);
        boton.setForeground(Color.BLACK);
        boton.setBackground(new Color(220, 230, 241));
        boton.setFocusPainted(false);
        boton.setOpaque(true);
        boton.setContentAreaFilled(true);
        boton.setBorderPainted(true);
        boton.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(COLOR_SECUNDARIO, 2),
                        BorderFactory.createEmptyBorder(12, 20, 12, 20)
                )
        );
    }

    public static void configurarTitulo(JLabel etiqueta) {
        etiqueta.setFont(FUENTE_TITULO);
        etiqueta.setForeground(COLOR_PRIMARIO);
    }

    public static void configurarPanel(JPanel panel) {
        panel.setBackground(COLOR_FONDO);
    }
}