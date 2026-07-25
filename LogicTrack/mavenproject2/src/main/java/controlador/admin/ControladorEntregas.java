package controlador.admin;

import javax.swing.JOptionPane;
import modelo.SistemaLogicTrack;
import modelo.entidades.Paquete;
import modelo.enums.EstadoPaquete;
import modelo.enums.ResultadoEntrega;
import modelo.estructuras.lista.ListaSimple;
import vista.admin.PanelEntregas;
import vista.admin.VentanaAdmin;

/**
 * Controla el registro de entregas exitosas y fallidas.
 *
 * @author Kendall Barboza
 */
public class ControladorEntregas {

    private final SistemaLogicTrack sistema;
    private final VentanaAdmin ventanaAdmin;
    private final PanelEntregas vista;

    public ControladorEntregas(
            SistemaLogicTrack sistema,
            VentanaAdmin ventanaAdmin) {

        if (sistema == null || ventanaAdmin == null) {
            throw new IllegalArgumentException(
                    "El sistema y la ventana administrativa son obligatorios."
            );
        }

        this.sistema = sistema;
        this.ventanaAdmin = ventanaAdmin;
        this.vista = new PanelEntregas();

        configurarEventos();
        actualizarTabla();
    }

    private void configurarEventos() {
        vista.getBotonRegistrar().addActionListener(
                evento -> registrarEntrega()
        );

        vista.getBotonActualizar().addActionListener(
                evento -> actualizarTabla()
        );

        vista.getBotonVolver().addActionListener(
                evento -> cerrarModulo()
        );
    }

    public void iniciar() {
        ventanaAdmin.setVisible(false);
        vista.setLocationRelativeTo(ventanaAdmin);
        vista.setVisible(true);
    }

    private void actualizarTabla() {
        vista.limpiarTabla();

        ListaSimple<Paquete> paquetes
                = sistema.getPaquetes();

        for (int indice = 0;
                indice < paquetes.getTamanio();
                indice++) {

            Paquete paquete = paquetes.obtener(indice);

            if (paquete.getEstado()
                    != EstadoPaquete.EN_TRANSITO) {

                continue;
            }

            String nombreTransportista
                    = paquete.getTransportistaAsignado() == null
                    ? "Sin asignar"
                    : paquete.getTransportistaAsignado()
                            .getNombre();

            vista.agregarFila(
                    paquete.getId(),
                    paquete.getDescripcion(),
                    paquete.getCentroOrigen().getNombre(),
                    paquete.getCentroDestino().getNombre(),
                    nombreTransportista,
                    paquete.getEstado().name()
            );
        }
    }

    private void registrarEntrega() {
        int fila = vista.getFilaSeleccionada();

        if (fila < 0) {
            mostrarAdvertencia(
                    "Seleccione un paquete en tránsito."
            );
            return;
        }

        int idPaquete = Integer.parseInt(
                String.valueOf(
                        vista.getValorTabla(fila, 0)
                )
        );

        ResultadoEntrega resultado
                = vista.getResultadoSeleccionado();

        if (resultado == null) {
            mostrarAdvertencia(
                    "Seleccione el resultado de la entrega."
            );
            return;
        }

        try {
            sistema.registrarEntrega(
                    idPaquete,
                    resultado
            );

            actualizarTabla();

            String mensaje;

            if (resultado == ResultadoEntrega.ENTREGADO) {
                mensaje = "Entrega registrada correctamente.";
            } else {
                mensaje = "Entrega fallida registrada. "
                        + "El paquete fue reencolado.";
            }

            JOptionPane.showMessageDialog(
                    vista,
                    mensaje,
                    "Registro exitoso",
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