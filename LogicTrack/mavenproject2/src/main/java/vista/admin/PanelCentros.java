package vista.admin;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import vista.componentes.Estilos;

/**
 * Ventana para gestionar los centros de distribución.
 *
 * Permite registrar, actualizar y eliminar centros,
 * además de visualizar el catálogo almacenado en la
 * lista enlazada simple.
 *
 * @author Kendall Barboza
 */
public class PanelCentros extends JFrame {

    private JTextField campoId;
    private JTextField campoNombre;
    private JTextField campoCiudad;

    private JButton botonRegistrar;
    private JButton botonActualizar;
    private JButton botonEliminar;
    private JButton botonLimpiar;
    private JButton botonVolver;

    private JTable tablaCentros;
    private DefaultTableModel modeloTabla;

    public PanelCentros() {
        inicializarVentana();
        inicializarComponentes();
    }

    private void inicializarVentana() {
        setTitle("LogiTrack - Gestión de Centros");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(850, 570);
        setMinimumSize(new Dimension(780, 520));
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
                "Gestión de Centros de Distribución"
        );

        Estilos.configurarTitulo(titulo);

        JPanel panelFormulario = crearPanelFormulario();
        JPanel panelBotones = crearPanelBotones();
        JScrollPane panelTabla = crearPanelTabla();

        JPanel panelSuperior = new JPanel(
                new BorderLayout(10, 10)
        );

        panelSuperior.setOpaque(false);
        panelSuperior.add(titulo, BorderLayout.NORTH);
        panelSuperior.add(panelFormulario, BorderLayout.CENTER);
        panelSuperior.add(panelBotones, BorderLayout.SOUTH);

        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(panelTabla, BorderLayout.CENTER);

        setContentPane(panelPrincipal);
    }

    private JPanel crearPanelFormulario() {
        JPanel panelFormulario = new JPanel(
                new GridLayout(3, 2, 12, 12)
        );

        panelFormulario.setOpaque(false);

        panelFormulario.setBorder(
                BorderFactory.createTitledBorder(
                        "Información del centro"
                )
        );

        JLabel etiquetaId = new JLabel("ID:");
        JLabel etiquetaNombre = new JLabel("Nombre:");
        JLabel etiquetaCiudad = new JLabel("Ciudad:");

        etiquetaId.setFont(Estilos.FUENTE_NORMAL);
        etiquetaNombre.setFont(Estilos.FUENTE_NORMAL);
        etiquetaCiudad.setFont(Estilos.FUENTE_NORMAL);

        campoId = new JTextField();
        campoNombre = new JTextField();
        campoCiudad = new JTextField();

        campoId.setFont(Estilos.FUENTE_NORMAL);
        campoNombre.setFont(Estilos.FUENTE_NORMAL);
        campoCiudad.setFont(Estilos.FUENTE_NORMAL);

        panelFormulario.add(etiquetaId);
        panelFormulario.add(campoId);

        panelFormulario.add(etiquetaNombre);
        panelFormulario.add(campoNombre);

        panelFormulario.add(etiquetaCiudad);
        panelFormulario.add(campoCiudad);

        return panelFormulario;
    }

    private JPanel crearPanelBotones() {
        JPanel panelBotones = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 10, 10)
        );

        panelBotones.setOpaque(false);

        botonRegistrar = new JButton("Registrar");
        botonActualizar = new JButton("Actualizar");
        botonEliminar = new JButton("Eliminar");
        botonLimpiar = new JButton("Limpiar");
        botonVolver = new JButton("Volver");

        Estilos.configurarBotonPrincipal(botonRegistrar);
        Estilos.configurarBotonPrincipal(botonActualizar);
        Estilos.configurarBotonPrincipal(botonEliminar);

        Estilos.configurarBotonSecundario(botonLimpiar);
        Estilos.configurarBotonSecundario(botonVolver);

        panelBotones.add(botonRegistrar);
        panelBotones.add(botonActualizar);
        panelBotones.add(botonEliminar);
        panelBotones.add(botonLimpiar);
        panelBotones.add(botonVolver);

        return panelBotones;
    }

    private JScrollPane crearPanelTabla() {
        modeloTabla = new DefaultTableModel(
                new Object[]{"ID", "Nombre", "Ciudad"},
                0
        ) {
            @Override
            public boolean isCellEditable(
                    int fila,
                    int columna) {

                return false;
            }
        };

        tablaCentros = new JTable(modeloTabla);
        tablaCentros.setFont(Estilos.FUENTE_NORMAL);
        tablaCentros.setRowHeight(25);
        tablaCentros.getTableHeader().setFont(
                Estilos.FUENTE_BOTON
        );

        tablaCentros.setSelectionMode(
                javax.swing.ListSelectionModel
                        .SINGLE_SELECTION
        );

        JScrollPane scrollTabla = new JScrollPane(tablaCentros);

        scrollTabla.setBorder(
                BorderFactory.createTitledBorder(
                        "Centros registrados"
                )
        );

        return scrollTabla;
    }

    public String getTextoId() {
        return campoId.getText().trim();
    }

    public String getTextoNombre() {
        return campoNombre.getText().trim();
    }

    public String getTextoCiudad() {
        return campoCiudad.getText().trim();
    }

    public void setTextoId(String id) {
        campoId.setText(id);
    }

    public void setTextoNombre(String nombre) {
        campoNombre.setText(nombre);
    }

    public void setTextoCiudad(String ciudad) {
        campoCiudad.setText(ciudad);
    }

    public void limpiarCampos() {
        campoId.setText("");
        campoNombre.setText("");
        campoCiudad.setText("");
        tablaCentros.clearSelection();
        campoId.requestFocus();
    }

    public void limpiarTabla() {
        modeloTabla.setRowCount(0);
    }

    public void agregarFila(
            int id,
            String nombre,
            String ciudad) {

        modeloTabla.addRow(
                new Object[]{id, nombre, ciudad}
        );
    }

    public int getFilaSeleccionada() {
        return tablaCentros.getSelectedRow();
    }

    public Object getValorTabla(
            int fila,
            int columna) {

        return modeloTabla.getValueAt(fila, columna);
    }

    public JButton getBotonRegistrar() {
        return botonRegistrar;
    }

    public JButton getBotonActualizar() {
        return botonActualizar;
    }

    public JButton getBotonEliminar() {
        return botonEliminar;
    }

    public JButton getBotonLimpiar() {
        return botonLimpiar;
    }

    public JButton getBotonVolver() {
        return botonVolver;
    }

    public JTable getTablaCentros() {
        return tablaCentros;
    }
}