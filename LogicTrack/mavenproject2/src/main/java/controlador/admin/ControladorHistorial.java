package controlador.admin;

import modelo.SistemaLogicTrack;
import vista.admin.PanelHistorial;
import vista.admin.VentanaAdmin;

/**
 * Controla la consulta no destructiva del historial de entregas.
 *
 * @author Kendall Barboza
 */
public class ControladorHistorial {

    private final SistemaLogicTrack sistema;
    private final VentanaAdmin ventanaAdmin;
    private final PanelHistorial vista;

    public ControladorHistorial(
            SistemaLogicTrack sistema,
            VentanaAdmin ventanaAdmin) {

        if (sistema == null || ventanaAdmin == null) {
            throw new IllegalArgumentException(
                    "El sistema y la ventana administrativa son obligatorios."
            );
        }

        this.sistema = sistema;
        this.ventanaAdmin = ventanaAdmin;
        this.vista = new PanelHistorial();

        configurarEventos();
        actualizarHistorial();
    }

    private void configurarEventos() {
        vista.getBotonActualizar().addActionListener(
                evento -> actualizarHistorial()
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

    private void actualizarHistorial() {
        vista.setContenidoHistorial(
                sistema.consultarHistorial()
        );
    }

    private void cerrarModulo() {
        vista.dispose();
        ventanaAdmin.setLocationRelativeTo(null);
        ventanaAdmin.setVisible(true);
    }
}