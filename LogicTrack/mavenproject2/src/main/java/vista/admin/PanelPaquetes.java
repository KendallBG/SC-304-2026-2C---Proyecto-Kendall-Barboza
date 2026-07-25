package vista.admin;

import java.awt.BorderLayout;
import java.awt.Component;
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
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import modelo.entidades.CentroDistribucion;
import vista.componentes.Estilos;

/**
 * Ventana para gestionar y navegar paquetes.
 *
 * @author Kendall Barboza
 */
public class PanelPaquetes extends JFrame {

    private JTextField campoId;
    private JTextField campoDescripcion;
    private JTextField campoPeso;
    private JTextField campoBusquedaId;

    private JComboBox<CentroDistribucion> comboOrigen;
    private JComboBox<CentroDistribucion> comboDestino;
    private JComboBox<CentroDistribucion> comboCentroNavegacion;

    private JButton botonRegistrar;
    private JButton botonActualizar;
    private JButton botonEliminar;
    private JButton botonLimpiar;
    private JButton botonAnterior;
    private JButton botonSiguiente;
    private JButton botonBuscar;
    private JButton botonVolver;

    private JLabel etiquetaPosicion;

    private JTable tablaPaquetes;
    private DefaultTableModel modeloTabla;

    public PanelPaquetes() {
        inicializarVentana();
        inicializarComponentes();
    }

    private void inicializarVentana() {
        setTitle("LogiTrack - Gestión de Paquetes");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1050, 720);
        setMinimumSize(new Dimension(950, 650));
        setLocationRelativeTo(null);
    }

    private void inicializarComponentes() {
        JPanel panelPrincipal = new JPanel(
                new BorderLayout(15, 15)
        );

        panelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        Estilos.configurarPanel(panelPrincipal);

        JLabel titulo = new JLabel("Gestión de Paquetes");
        Estilos.configurarTitulo(titulo);

        JPanel panelFormulario = crearPanelFormulario();
        JPanel panelAcciones = crearPanelAcciones();
        JPanel panelNavegacion = crearPanelNavegacion();
        JScrollPane panelTabla = crearPanelTabla();

        JPanel panelSuperior = new JPanel(
                new BorderLayout(10, 10)
        );

        panelSuperior.setOpaque(false);
        panelSuperior.add(titulo, BorderLayout.NORTH);
        panelSuperior.add(panelFormulario, BorderLayout.CENTER);
        panelSuperior.add(panelAcciones, BorderLayout.SOUTH);

        JPanel panelInferior = new JPanel(
                new BorderLayout(10, 10)
        );

        panelInferior.setOpaque(false);
        panelInferior.add(panelNavegacion, BorderLayout.CENTER);
        panelInferior.add(botonVolver, BorderLayout.SOUTH);

        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(panelTabla, BorderLayout.CENTER);
        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);

        setContentPane(panelPrincipal);
    }

    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel(
                new GridLayout(5, 2, 10, 10)
        );

        panel.setOpaque(false);
        panel.setBorder(
                BorderFactory.createTitledBorder(
                        "Información del paquete"
                )
        );

        campoId = new JTextField();
        campoDescripcion = new JTextField();
        campoPeso = new JTextField();

        comboOrigen = new JComboBox<>();
        comboDestino = new JComboBox<>();

        campoId.setEditable(false);

        configurarCampo(campoId);
        configurarCampo(campoDescripcion);
        configurarCampo(campoPeso);

        comboOrigen.setFont(Estilos.FUENTE_NORMAL);
        comboDestino.setFont(Estilos.FUENTE_NORMAL);

        agregarCampo(panel, "ID autogenerado:", campoId);
        agregarCampo(panel, "Descripción:", campoDescripcion);
        agregarCampo(panel, "Peso en kg:", campoPeso);
        agregarCampo(panel, "Centro de origen:", comboOrigen);
        agregarCampo(panel, "Centro de destino:", comboDestino);

        return panel;
    }

    private JPanel crearPanelAcciones() {
        JPanel panel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 8, 8)
        );

        panel.setOpaque(false);

        botonRegistrar = new JButton("Registrar");
        botonActualizar = new JButton("Actualizar");
        botonEliminar = new JButton("Eliminar");
        botonLimpiar = new JButton("Limpiar");

        Estilos.configurarBotonPrincipal(botonRegistrar);
        Estilos.configurarBotonPrincipal(botonActualizar);
        Estilos.configurarBotonPrincipal(botonEliminar);
        Estilos.configurarBotonSecundario(botonLimpiar);

        panel.add(botonRegistrar);
        panel.add(botonActualizar);
        panel.add(botonEliminar);
        panel.add(botonLimpiar);

        return panel;
    }

    private JPanel crearPanelNavegacion() {
        JPanel panel = new JPanel(
                new GridLayout(2, 1, 8, 8)
        );

        panel.setOpaque(false);
        panel.setBorder(
                BorderFactory.createTitledBorder(
                        "Navegación y búsqueda"
                )
        );

        JPanel filaNavegacion = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 8, 5)
        );

        filaNavegacion.setOpaque(false);

        comboCentroNavegacion = new JComboBox<>();
        comboCentroNavegacion.setFont(Estilos.FUENTE_NORMAL);

        botonAnterior = new JButton("Anterior");
        botonSiguiente = new JButton("Siguiente");

        etiquetaPosicion = new JLabel(
                "Sin paquetes",
                SwingConstants.CENTER
        );

        etiquetaPosicion.setFont(Estilos.FUENTE_NORMAL);

        Estilos.configurarBotonSecundario(botonAnterior);
        Estilos.configurarBotonSecundario(botonSiguiente);

        filaNavegacion.add(
                new JLabel("Centro:")
        );
        filaNavegacion.add(comboCentroNavegacion);
        filaNavegacion.add(botonAnterior);
        filaNavegacion.add(etiquetaPosicion);
        filaNavegacion.add(botonSiguiente);

        JPanel filaBusqueda = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 8, 5)
        );

        filaBusqueda.setOpaque(false);

        campoBusquedaId = new JTextField(10);
        configurarCampo(campoBusquedaId);

        botonBuscar = new JButton("Buscar por ID");
        Estilos.configurarBotonPrincipal(botonBuscar);

        filaBusqueda.add(
                new JLabel("Búsqueda recursiva:")
        );
        filaBusqueda.add(campoBusquedaId);
        filaBusqueda.add(botonBuscar);

        panel.add(filaNavegacion);
        panel.add(filaBusqueda);

        botonVolver = new JButton("Volver");
        Estilos.configurarBotonSecundario(botonVolver);

        return panel;
    }

    private JScrollPane crearPanelTabla() {
        modeloTabla = new DefaultTableModel(
                new Object[]{
                    "ID",
                    "Descripción",
                    "Peso",
                    "Origen",
                    "Destino",
                    "Estado"
                },
                0
        ) {
            @Override
            public boolean isCellEditable(
                    int fila,
                    int columna) {

                return false;
            }
        };

        tablaPaquetes = new JTable(modeloTabla);
        tablaPaquetes.setFont(Estilos.FUENTE_NORMAL);
        tablaPaquetes.setRowHeight(25);

        tablaPaquetes.getTableHeader().setFont(
                Estilos.FUENTE_BOTON
        );

        tablaPaquetes.setSelectionMode(
                javax.swing.ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scroll = new JScrollPane(tablaPaquetes);

        scroll.setBorder(
                BorderFactory.createTitledBorder(
                        "Paquetes registrados"
                )
        );

        return scroll;
    }

    private void agregarCampo(
            JPanel panel,
            String texto,
            Component componente) {

        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(Estilos.FUENTE_NORMAL);

        panel.add(etiqueta);
        panel.add(componente);
    }

    private void configurarCampo(JTextField campo) {
        campo.setFont(Estilos.FUENTE_NORMAL);
    }

    public String getTextoDescripcion() {
        return campoDescripcion.getText().trim();
    }

    public String getTextoPeso() {
        return campoPeso.getText().trim();
    }

    public String getTextoBusquedaId() {
        return campoBusquedaId.getText().trim();
    }

    public void setTextoId(String id) {
        campoId.setText(id);
    }

    public void setTextoDescripcion(String descripcion) {
        campoDescripcion.setText(descripcion);
    }

    public void setTextoPeso(String peso) {
        campoPeso.setText(peso);
    }

    public CentroDistribucion getCentroOrigenSeleccionado() {
        return (CentroDistribucion)
                comboOrigen.getSelectedItem();
    }

    public CentroDistribucion getCentroDestinoSeleccionado() {
        return (CentroDistribucion)
                comboDestino.getSelectedItem();
    }

    public CentroDistribucion getCentroNavegacionSeleccionado() {
        return (CentroDistribucion)
                comboCentroNavegacion.getSelectedItem();
    }

    public void seleccionarCentroOrigen(
            CentroDistribucion centro) {

        comboOrigen.setSelectedItem(centro);
    }

    public void seleccionarCentroDestino(
            CentroDistribucion centro) {

        comboDestino.setSelectedItem(centro);
    }

    public void limpiarCombosCentros() {
        comboOrigen.removeAllItems();
        comboDestino.removeAllItems();
        comboCentroNavegacion.removeAllItems();
    }

    public void agregarCentroACombos(
            CentroDistribucion centro) {

        comboOrigen.addItem(centro);
        comboDestino.addItem(centro);
        comboCentroNavegacion.addItem(centro);
    }

    public void limpiarCampos() {
        campoId.setText("");
        campoDescripcion.setText("");
        campoPeso.setText("");
        campoBusquedaId.setText("");

        if (comboOrigen.getItemCount() > 0) {
            comboOrigen.setSelectedIndex(0);
        }

        if (comboDestino.getItemCount() > 1) {
            comboDestino.setSelectedIndex(1);
        }

        tablaPaquetes.clearSelection();
    }

    public void cargarDatosPaquete(
            int id,
            String descripcion,
            double peso,
            CentroDistribucion origen,
            CentroDistribucion destino) {

        setTextoId(String.valueOf(id));
        setTextoDescripcion(descripcion);
        setTextoPeso(String.valueOf(peso));
        seleccionarCentroOrigen(origen);
        seleccionarCentroDestino(destino);
    }

    public void setTextoPosicion(String texto) {
        etiquetaPosicion.setText(texto);
    }

    public void limpiarTabla() {
        modeloTabla.setRowCount(0);
    }

    public void agregarFila(
            int id,
            String descripcion,
            double peso,
            String origen,
            String destino,
            String estado) {

        modeloTabla.addRow(
                new Object[]{
                    id,
                    descripcion,
                    peso,
                    origen,
                    destino,
                    estado
                }
        );
    }

    public void seleccionarFilaPorId(int id) {
        for (int fila = 0;
                fila < modeloTabla.getRowCount();
                fila++) {

            int idFila = Integer.parseInt(
                    String.valueOf(
                            modeloTabla.getValueAt(fila, 0)
                    )
            );

            if (idFila == id) {
                tablaPaquetes.setRowSelectionInterval(
                        fila,
                        fila
                );

                tablaPaquetes.scrollRectToVisible(
                        tablaPaquetes.getCellRect(
                                fila,
                                0,
                                true
                        )
                );

                return;
            }
        }
    }

    public int getFilaSeleccionada() {
        return tablaPaquetes.getSelectedRow();
    }

    public Object getValorTabla(int fila, int columna) {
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

    public JButton getBotonAnterior() {
        return botonAnterior;
    }

    public JButton getBotonSiguiente() {
        return botonSiguiente;
    }

    public JButton getBotonBuscar() {
        return botonBuscar;
    }

    public JButton getBotonVolver() {
        return botonVolver;
    }

    public JTable getTablaPaquetes() {
        return tablaPaquetes;
    }

    public JComboBox<CentroDistribucion>
            getComboCentroNavegacion() {

        return comboCentroNavegacion;
    }
}