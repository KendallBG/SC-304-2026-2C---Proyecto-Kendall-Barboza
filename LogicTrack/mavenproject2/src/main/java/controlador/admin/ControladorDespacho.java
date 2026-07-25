package controlador.admin;

import javax.swing.JOptionPane;
import modelo.SistemaLogicTrack;
import modelo.entidades.CentroDistribucion;
import modelo.entidades.Paquete;
import modelo.entidades.Transportista;
import modelo.estructuras.lista.ListaSimple;
import vista.admin.PanelDespacho;
import vista.admin.VentanaAdmin;

/**
 * Controla el despacho FIFO de paquetes.
 *
 * @author Kendall Barboza
 */
public class ControladorDespacho {

    private final SistemaLogicTrack sistema;
    private final VentanaAdmin ventanaAdmin;
    private final PanelDespacho vista;

    public ControladorDespacho(
            SistemaLogicTrack sistema,
            VentanaAdmin ventanaAdmin) {

        if (sistema == null || ventanaAdmin == null) {
            throw new IllegalArgumentException(
                    "El sistema y la ventana administrativa son obligatorios."
            );
        }

        this.sistema = sistema;
        this.ventanaAdmin = ventanaAdmin;
        this.vista = new PanelDespacho();

        cargarCentros();
        cargarTransportistas();
        configurarEventos();
        actualizarCola();
    }

    private void configurarEventos() {
        vista.getBotonActualizar().addActionListener(
                evento -> actualizarCola()
        );

        vista.getBotonDespachar().addActionListener(
                evento -> despacharSiguiente()
        );

        vista.getBotonVolver().addActionListener(
                evento -> cerrarModulo()
        );

        vista.getComboCentros().addActionListener(
                evento -> actualizarCola()
        );
    }

    public void iniciar() {
        ventanaAdmin.setVisible(false);
        vista.setLocationRelativeTo(ventanaAdmin);
        vista.setVisible(true);
    }

    private void cargarCentros() {
        vista.limpiarCentros();

        ListaSimple<CentroDistribucion> centros
                = sistema.getCentros();

        for (int indice = 0;
                indice < centros.getTamanio();
                indice++) {

            vista.agregarCentro(
                    centros.obtener(indice)
            );
        }
    }

    private void cargarTransportistas() {
        vista.limpiarTransportistas();

        ListaSimple<Transportista> transportistas
                = sistema.getTransportistas();

        for (int indice = 0;
                indice < transportistas.getTamanio();
                indice++) {

            vista.agregarTransportista(
                    transportistas.obtener(indice)
            );
        }
    }

    private void actualizarCola() {
        CentroDistribucion centro
                = vista.getCentroSeleccionado();

        if (centro == null) {
            vista.setContenidoCola(
                    "No existen centros disponibles."
            );
            return;
        }

        String contenido
                = sistema.consultarColaDespacho(
                        centro.getId()
                );

        vista.setContenidoCola(
                "Centro: "
                + centro.getNombre()
                + System.lineSeparator()
                + "Cantidad de paquetes: "
                + centro.getColaDespacho().getTamanio()
                + System.lineSeparator()
                + System.lineSeparator()
                + contenido
        );
    }

    private void despacharSiguiente() {
        CentroDistribucion centro
                = vista.getCentroSeleccionado();

        Transportista transportista
                = vista.getTransportistaSeleccionado();

        if (centro == null) {
            mostrarAdvertencia(
                    "Debe seleccionar un centro."
            );
            return;
        }

        if (transportista == null) {
            mostrarAdvertencia(
                    "Debe seleccionar un transportista."
            );
            return;
        }

        try {
            Paquete paquete
                    = sistema.despacharSiguientePaquete(
                            centro.getId(),
                            transportista
                    );

            actualizarCola();

            JOptionPane.showMessageDialog(
                    vista,
                    "Paquete #"
                    + paquete.getId()
                    + " despachado correctamente."
                    + System.lineSeparator()
                    + "Transportista: "
                    + transportista.getNombre()
                    + System.lineSeparator()
                    + "Estado: "
                    + paquete.getEstado(),
                    "Despacho exitoso",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (IllegalArgumentException
                | IllegalStateException excepcion) {

            mostrarAdvertencia(
                    excepcion.getMessage()
            );
        }
    }

    private void cerrarModulo() {
        vista.dispose();
        ventanaAdmin.setLocationRelativeTo(null);
        ventanaAdmin.setVisible(true);
    }

    private void mostrarAdvertencia(String mensaje) {
        JOptionPane.showMessageDialog(
                vista,
                mensaje,
                "Advertencia",
                JOptionPane.WARNING_MESSAGE
        );
    }
}