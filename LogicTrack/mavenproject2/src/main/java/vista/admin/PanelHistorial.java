package vista.admin;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import vista.componentes.Estilos;

/**
 * Ventana para consultar el historial LIFO de entregas.
 *
 * @author Kendall Barboza
 */
public class PanelHistorial extends JFrame {

    private JTextArea areaHistorial;
    private JButton botonActualizar;
    private JButton botonVolver;

    public PanelHistorial() {
        inicializarVentana();
        inicializarComponentes();
    }

    private void inicializarVentana() {
        setTitle("LogiTrack - Historial de Entregas");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(800, 550);
        setMinimumSize(new Dimension(700, 480));
        setLocationRelativeTo(null);
    }

    private void inicializarComponentes() {
        JPanel panelPrincipal = new JPanel(
                new BorderLayout(15, 15)
        );

        panelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );

        Estilos.configurarPanel(panelPrincipal);

        JLabel titulo = new JLabel(
                "Historial de Entregas - Pila LIFO"
        );

        Estilos.configurarTitulo(titulo);

        areaHistorial = new JTextArea();
        areaHistorial.setEditable(false);
        areaHistorial.setFont(Estilos.FUENTE_NORMAL);
        areaHistorial.setLineWrap(true);
        areaHistorial.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(areaHistorial);

        scroll.setBorder(
                BorderFactory.createTitledBorder(
                        "Más reciente primero"
                )
        );

        JPanel panelBotones = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 12, 10)
        );

        panelBotones.setOpaque(false);

        botonActualizar = new JButton("Actualizar");
        botonVolver = new JButton("Volver");

        Estilos.configurarBotonPrincipal(botonActualizar);
        Estilos.configurarBotonSecundario(botonVolver);

        panelBotones.add(botonActualizar);
        panelBotones.add(botonVolver);

        panelPrincipal.add(titulo, BorderLayout.NORTH);
        panelPrincipal.add(scroll, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        setContentPane(panelPrincipal);
    }

    public void setContenidoHistorial(String contenido) {
        areaHistorial.setText(contenido);
        areaHistorial.setCaretPosition(0);
    }

    public JButton getBotonActualizar() {
        return botonActualizar;
    }

    public JButton getBotonVolver() {
        return botonVolver;
    }
}