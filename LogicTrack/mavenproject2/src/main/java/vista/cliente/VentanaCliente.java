package vista.cliente;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import vista.componentes.Estilos;

/**
 * Menú principal del rol cliente.
 *
 * @author Kendall Barboza
 */
public class VentanaCliente extends JFrame {

    private JButton botonRastrear;
    private JButton botonRutas;
    private JButton botonRanking;
    private JButton botonHistorial;
    private JButton botonCerrarSesion;

    public VentanaCliente() {
        inicializarVentana();
        inicializarComponentes();
    }

    private void inicializarVentana() {
        setTitle("LogiTrack - Cliente");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(760, 500);
        setMinimumSize(new Dimension(680, 450));
        setLocationRelativeTo(null);
    }

    private void inicializarComponentes() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(20, 20));
        panelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(30, 40, 30, 40)
        );
        Estilos.configurarPanel(panelPrincipal);

        JLabel titulo = new JLabel(
                "Consultas del Cliente",
                SwingConstants.CENTER
        );
        Estilos.configurarTitulo(titulo);

        JLabel subtitulo = new JLabel(
                "Seleccione la información que desea consultar",
                SwingConstants.CENTER
        );
        subtitulo.setFont(Estilos.FUENTE_NORMAL);
        subtitulo.setForeground(Estilos.COLOR_TEXTO);

        JPanel panelEncabezado = new JPanel(
                new GridLayout(2, 1, 0, 8)
        );
        panelEncabezado.setOpaque(false);
        panelEncabezado.add(titulo);
        panelEncabezado.add(subtitulo);

        JPanel panelOpciones = new JPanel(
                new GridLayout(5, 1, 12, 12)
        );
        panelOpciones.setOpaque(false);
        panelOpciones.setBorder(
                BorderFactory.createEmptyBorder(25, 100, 25, 100)
        );

        botonRastrear = new JButton("Rastrear Paquete");
        botonRutas = new JButton("Consultar Rutas");
        botonRanking = new JButton("Ranking de Transportistas");
        botonHistorial = new JButton("Historial de Entregas");
        botonCerrarSesion = new JButton("Cerrar Sesión");

        Estilos.configurarBotonPrincipal(botonRastrear);
        Estilos.configurarBotonPrincipal(botonRutas);
        Estilos.configurarBotonPrincipal(botonRanking);
        Estilos.configurarBotonSecundario(botonHistorial);
        Estilos.configurarBotonSecundario(botonCerrarSesion);

        panelOpciones.add(botonRastrear);
        panelOpciones.add(botonRutas);
        panelOpciones.add(botonRanking);
        panelOpciones.add(botonHistorial);
        panelOpciones.add(botonCerrarSesion);

        panelPrincipal.add(panelEncabezado, BorderLayout.NORTH);
        panelPrincipal.add(panelOpciones, BorderLayout.CENTER);

        setContentPane(panelPrincipal);
    }

    public JButton getBotonRastrear() {
        return botonRastrear;
    }

    public JButton getBotonRutas() {
        return botonRutas;
    }

    public JButton getBotonRanking() {
        return botonRanking;
    }

    public JButton getBotonHistorial() {
        return botonHistorial;
    }

    public JButton getBotonCerrarSesion() {
        return botonCerrarSesion;
    }
}