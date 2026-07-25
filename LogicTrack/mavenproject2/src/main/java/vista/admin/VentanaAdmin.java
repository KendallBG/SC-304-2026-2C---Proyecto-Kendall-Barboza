package vista.admin;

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
 * Menú principal del rol administrador.
 *
 * @author Kendall Barboza
 */
public class VentanaAdmin extends JFrame {

    private JButton botonCentros;
    private JButton botonPaquetes;
    private JButton botonDespacho;
    private JButton botonEntregas;
    private JButton botonHistorial;
    private JButton botonGuardar;
    private JButton botonCargar;
    private JButton botonCerrarSesion;

    public VentanaAdmin() {
        inicializarVentana();
        inicializarComponentes();
    }

    private void inicializarVentana() {
        setTitle("LogiTrack - Administrador");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 650);
        setMinimumSize(new Dimension(800, 580));
        setLocationRelativeTo(null);
    }

    private void inicializarComponentes() {
        JPanel panelPrincipal = new JPanel(
                new BorderLayout(20, 20)
        );

        panelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(
                        30,
                        40,
                        30,
                        40
                )
        );

        Estilos.configurarPanel(panelPrincipal);

        JLabel titulo = new JLabel(
                "Panel de Administración",
                SwingConstants.CENTER
        );

        Estilos.configurarTitulo(titulo);

        JLabel subtitulo = new JLabel(
                "Seleccione una operación",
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
                new GridLayout(4, 2, 18, 18)
        );

        panelOpciones.setOpaque(false);

        panelOpciones.setBorder(
                BorderFactory.createEmptyBorder(
                        30,
                        40,
                        30,
                        40
                )
        );

        botonCentros = new JButton(
                "Gestión de Centros"
        );

        botonPaquetes = new JButton(
                "Gestión de Paquetes"
        );

        botonDespacho = new JButton(
                "Despacho de Paquetes"
        );

        botonEntregas = new JButton(
                "Registrar Entrega"
        );

        botonHistorial = new JButton(
                "Historial de Entregas"
        );

        botonGuardar = new JButton(
                "Guardar Datos"
        );

        botonCargar = new JButton(
                "Cargar Datos"
        );

        botonCerrarSesion = new JButton(
                "Cerrar Sesión"
        );

        Estilos.configurarBotonPrincipal(botonCentros);
        Estilos.configurarBotonPrincipal(botonPaquetes);
        Estilos.configurarBotonPrincipal(botonDespacho);
        Estilos.configurarBotonPrincipal(botonEntregas);

        Estilos.configurarBotonSecundario(botonHistorial);
        Estilos.configurarBotonSecundario(botonGuardar);
        Estilos.configurarBotonSecundario(botonCargar);
        Estilos.configurarBotonSecundario(botonCerrarSesion);

        panelOpciones.add(botonCentros);
        panelOpciones.add(botonPaquetes);
        panelOpciones.add(botonDespacho);
        panelOpciones.add(botonEntregas);
        panelOpciones.add(botonHistorial);
        panelOpciones.add(botonGuardar);
        panelOpciones.add(botonCargar);
        panelOpciones.add(botonCerrarSesion);

        panelPrincipal.add(
                panelEncabezado,
                BorderLayout.NORTH
        );

        panelPrincipal.add(
                panelOpciones,
                BorderLayout.CENTER
        );

        setContentPane(panelPrincipal);
    }

    public JButton getBotonCentros() {
        return botonCentros;
    }

    public JButton getBotonPaquetes() {
        return botonPaquetes;
    }

    public JButton getBotonDespacho() {
        return botonDespacho;
    }

    public JButton getBotonEntregas() {
        return botonEntregas;
    }

    public JButton getBotonHistorial() {
        return botonHistorial;
    }

    public JButton getBotonGuardar() {
        return botonGuardar;
    }

    public JButton getBotonCargar() {
        return botonCargar;
    }

    public JButton getBotonCerrarSesion() {
        return botonCerrarSesion;
    }
}