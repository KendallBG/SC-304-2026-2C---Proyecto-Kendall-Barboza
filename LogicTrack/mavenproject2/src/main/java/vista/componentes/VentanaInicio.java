package vista.componentes;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Pantalla inicial para seleccionar el rol de usuario.
 *
 * @author Kendall Barboza
 */
public class VentanaInicio extends JFrame {

    private JButton botonAdministrador;
    private JButton botonCliente;

    public VentanaInicio() {
        inicializarVentana();
        inicializarComponentes();
    }

    private void inicializarVentana() {
        setTitle("LogiTrack - Selección de rol");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(650, 420);
        setMinimumSize(new Dimension(600, 380));
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void inicializarComponentes() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(20, 20));

        panelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(40, 55, 40, 55)
        );

        Estilos.configurarPanel(panelPrincipal);

        JLabel titulo = new JLabel(
                "LogiTrack",
                SwingConstants.CENTER
        );

        Estilos.configurarTitulo(titulo);

        JLabel subtitulo = new JLabel(
                "Sistema de Gestión Logística de Envíos",
                SwingConstants.CENTER
        );

        subtitulo.setFont(Estilos.FUENTE_SUBTITULO);
        subtitulo.setForeground(Estilos.COLOR_TEXTO);

        JPanel panelEncabezado = new JPanel(
                new GridLayout(2, 1, 0, 8)
        );

        panelEncabezado.setOpaque(false);
        panelEncabezado.add(titulo);
        panelEncabezado.add(subtitulo);

        JPanel panelCentro = new JPanel(
                new GridLayout(2, 1, 15, 15)
        );

        panelCentro.setOpaque(false);

        panelCentro.setBorder(
                BorderFactory.createEmptyBorder(35, 80, 35, 80)
        );

        botonAdministrador = new JButton(
                "Ingresar como Administrador"
        );

        botonCliente = new JButton(
                "Ingresar como Cliente"
        );

        Estilos.configurarBotonPrincipal(botonAdministrador);
        Estilos.configurarBotonSecundario(botonCliente);

        panelCentro.add(botonAdministrador);
        panelCentro.add(botonCliente);

        JLabel piePagina = new JLabel(
                "Seleccione el rol con el que desea ingresar",
                SwingConstants.CENTER
        );

        piePagina.setFont(Estilos.FUENTE_NORMAL);
        piePagina.setForeground(Estilos.COLOR_TEXTO);

        JPanel panelPie = new JPanel(new FlowLayout());
        panelPie.setOpaque(false);
        panelPie.add(piePagina);

        panelPrincipal.add(panelEncabezado, BorderLayout.NORTH);
        panelPrincipal.add(panelCentro, BorderLayout.CENTER);
        panelPrincipal.add(panelPie, BorderLayout.SOUTH);

        setContentPane(panelPrincipal);
    }

    public JButton getBotonAdministrador() {
        return botonAdministrador;
    }

    public JButton getBotonCliente() {
        return botonCliente;
    }
}