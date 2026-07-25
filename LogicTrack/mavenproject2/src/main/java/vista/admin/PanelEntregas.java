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
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import modelo.enums.ResultadoEntrega;
import vista.componentes.Estilos;

/**
 * Ventana para registrar el resultado de paquetes en tránsito.
 *
 * @author Kendall Barboza
 */
public class PanelEntregas extends JFrame {

    private JTable tablaPaquetes;
    private DefaultTableModel modeloTabla;

    private JComboBox<ResultadoEntrega> comboResultado;

    private JButton botonRegistrar;
    private JButton botonActualizar;
    private JButton botonVolver;

    public PanelEntregas() {
        inicializarVentana();
        inicializarComponentes();
    }

    private void inicializarVentana() {
        setTitle("LogiTrack - Registro de Entregas");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(950, 600);
        setMinimumSize(new Dimension(850, 520));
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
                "Registro de Entregas"
        );

        Estilos.configurarTitulo(titulo);

        JScrollPane panelTabla = crearPanelTabla();
        JPanel panelResultado = crearPanelResultado();
        JPanel panelBotones = crearPanelBotones();

        JPanel panelSuperior = new JPanel(
                new BorderLayout(10, 10)
        );

        panelSuperior.setOpaque(false);
        panelSuperior.add(titulo, BorderLayout.NORTH);
        panelSuperior.add(panelResultado, BorderLayout.CENTER);

        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(panelTabla, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        setContentPane(panelPrincipal);
    }

    private JScrollPane crearPanelTabla() {
        modeloTabla = new DefaultTableModel(
                new Object[]{
                    "ID",
                    "Descripción",
                    "Origen",
                    "Destino",
                    "Transportista",
                    "Estado"
                },
                0
        ) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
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
                        "Paquetes en tránsito"
                )
        );

        return scroll;
    }

    private JPanel crearPanelResultado() {
        JPanel panel = new JPanel(
                new GridLayout(1, 2, 12, 12)
        );

        panel.setOpaque(false);

        panel.setBorder(
                BorderFactory.createTitledBorder(
                        "Resultado de la entrega"
                )
        );

        JLabel etiqueta = new JLabel(
                "Seleccione el resultado:"
        );

        etiqueta.setFont(Estilos.FUENTE_NORMAL);

        comboResultado = new JComboBox<>(
                ResultadoEntrega.values()
        );

        comboResultado.setFont(Estilos.FUENTE_NORMAL);

        panel.add(etiqueta);
        panel.add(comboResultado);

        return panel;
    }

    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 12, 10)
        );

        panel.setOpaque(false);

        botonRegistrar = new JButton("Registrar Entrega");
        botonActualizar = new JButton("Actualizar Lista");
        botonVolver = new JButton("Volver");

        Estilos.configurarBotonPrincipal(botonRegistrar);
        Estilos.configurarBotonSecundario(botonActualizar);
        Estilos.configurarBotonSecundario(botonVolver);

        panel.add(botonRegistrar);
        panel.add(botonActualizar);
        panel.add(botonVolver);

        return panel;
    }

    public void limpiarTabla() {
        modeloTabla.setRowCount(0);
    }

    public void agregarFila(
            int id,
            String descripcion,
            String origen,
            String destino,
            String transportista,
            String estado) {

        modeloTabla.addRow(
                new Object[]{
                    id,
                    descripcion,
                    origen,
                    destino,
                    transportista,
                    estado
                }
        );
    }

    public int getFilaSeleccionada() {
        return tablaPaquetes.getSelectedRow();
    }

    public Object getValorTabla(int fila, int columna) {
        return modeloTabla.getValueAt(fila, columna);
    }

    public ResultadoEntrega getResultadoSeleccionado() {
        return (ResultadoEntrega) comboResultado.getSelectedItem();
    }

    public JButton getBotonRegistrar() {
        return botonRegistrar;
    }

    public JButton getBotonActualizar() {
        return botonActualizar;
    }

    public JButton getBotonVolver() {
        return botonVolver;
    }
}