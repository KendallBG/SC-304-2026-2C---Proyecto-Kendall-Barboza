package vista.admin;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import modelo.entidades.CentroDistribucion;
import modelo.entidades.Transportista;
import vista.componentes.Estilos;

/**
 * Ventana para consultar y despachar paquetes en orden FIFO.
 *
 * @author Kendall Barboza
 */
public class PanelDespacho extends JFrame {

    private JComboBox<CentroDistribucion> comboCentros;
    private JComboBox<Transportista> comboTransportistas;

    private JTextArea areaCola;

    private JButton botonActualizar;
    private JButton botonDespachar;
    private JButton botonVolver;

    public PanelDespacho() {
        inicializarVentana();
        inicializarComponentes();
    }

    private void inicializarVentana() {
        setTitle("LogiTrack - Despacho de Paquetes");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(800, 570);
        setMinimumSize(new Dimension(720, 500));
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
                "Despacho de Paquetes - Cola FIFO"
        );

        Estilos.configurarTitulo(titulo);

        JPanel panelSeleccion = crearPanelSeleccion();
        JScrollPane panelCola = crearPanelCola();
        JPanel panelBotones = crearPanelBotones();

        JPanel panelSuperior = new JPanel(
                new BorderLayout(10, 10)
        );

        panelSuperior.setOpaque(false);
        panelSuperior.add(titulo, BorderLayout.NORTH);
        panelSuperior.add(panelSeleccion, BorderLayout.CENTER);

        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(panelCola, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        setContentPane(panelPrincipal);
    }

    private JPanel crearPanelSeleccion() {
        JPanel panel = new JPanel(
                new GridLayout(2, 2, 12, 12)
        );

        panel.setOpaque(false);

        panel.setBorder(
                BorderFactory.createTitledBorder(
                        "Datos del despacho"
                )
        );

        JLabel etiquetaCentro = new JLabel(
                "Centro de distribución:"
        );

        JLabel etiquetaTransportista = new JLabel(
                "Transportista:"
        );

        etiquetaCentro.setFont(Estilos.FUENTE_NORMAL);
        etiquetaTransportista.setFont(Estilos.FUENTE_NORMAL);

        comboCentros = new JComboBox<>();
        comboTransportistas = new JComboBox<>();

        comboCentros.setFont(Estilos.FUENTE_NORMAL);
        comboTransportistas.setFont(Estilos.FUENTE_NORMAL);

        panel.add(etiquetaCentro);
        panel.add(comboCentros);
        panel.add(etiquetaTransportista);
        panel.add(comboTransportistas);

        return panel;
    }

    private JScrollPane crearPanelCola() {
        areaCola = new JTextArea();

        areaCola.setEditable(false);
        areaCola.setFont(Estilos.FUENTE_NORMAL);
        areaCola.setLineWrap(true);
        areaCola.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(areaCola);

        scroll.setBorder(
                BorderFactory.createTitledBorder(
                        "Cola de despacho "
                        + "(primero en entrar, primero en salir)"
                )
        );

        return scroll;
    }

    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 12, 10)
        );

        panel.setOpaque(false);

        botonActualizar = new JButton("Actualizar Cola");
        botonDespachar = new JButton("Despachar Siguiente");
        botonVolver = new JButton("Volver");

        Estilos.configurarBotonSecundario(botonActualizar);
        Estilos.configurarBotonPrincipal(botonDespachar);
        Estilos.configurarBotonSecundario(botonVolver);

        panel.add(botonActualizar);
        panel.add(botonDespachar);
        panel.add(botonVolver);

        return panel;
    }

    public void limpiarCentros() {
        comboCentros.removeAllItems();
    }

    public void agregarCentro(
            CentroDistribucion centro) {

        comboCentros.addItem(centro);
    }

    public CentroDistribucion getCentroSeleccionado() {
        return (CentroDistribucion)
                comboCentros.getSelectedItem();
    }

    public void limpiarTransportistas() {
        comboTransportistas.removeAllItems();
    }

    public void agregarTransportista(
            Transportista transportista) {

        comboTransportistas.addItem(transportista);
    }

    public Transportista getTransportistaSeleccionado() {
        return (Transportista)
                comboTransportistas.getSelectedItem();
    }

    public void setContenidoCola(String contenido) {
        areaCola.setText(contenido);
        areaCola.setCaretPosition(0);
    }

    public JButton getBotonActualizar() {
        return botonActualizar;
    }

    public JButton getBotonDespachar() {
        return botonDespachar;
    }

    public JButton getBotonVolver() {
        return botonVolver;
    }

    public JComboBox<CentroDistribucion> getComboCentros() {
        return comboCentros;
    }
}