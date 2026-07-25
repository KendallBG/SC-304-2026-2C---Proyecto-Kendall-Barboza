package controlador;

import controlador.admin.ControladorAdmin;
import controlador.cliente.ControladorCliente;
import modelo.SistemaLogicTrack;
import vista.componentes.VentanaInicio;

/**
 * Controla la selección del rol inicial.
 *
 * @author Kendall Barboza
 */
public class ControladorInicio {

    private final SistemaLogicTrack sistema;
    private final VentanaInicio vista;

    public ControladorInicio(
            SistemaLogicTrack sistema,
            VentanaInicio vista) {

        if (sistema == null) {
            throw new IllegalArgumentException(
                    "El sistema es obligatorio."
            );
        }

        if (vista == null) {
            throw new IllegalArgumentException(
                    "La vista inicial es obligatoria."
            );
        }

        this.sistema = sistema;
        this.vista = vista;

        configurarEventos();
    }

    private void configurarEventos() {
        vista.getBotonAdministrador().addActionListener(
                evento -> abrirAdministrador()
        );

        vista.getBotonCliente().addActionListener(
                evento -> abrirCliente()
        );
    }

    public void iniciar() {
        vista.setVisible(true);
    }

    private void abrirAdministrador() {
        vista.setVisible(false);

        ControladorAdmin controladorAdmin
                = new ControladorAdmin(sistema, vista);

        controladorAdmin.iniciar();
    }

    private void abrirCliente() {
        vista.setVisible(false);

        ControladorCliente controladorCliente
                = new ControladorCliente(sistema, vista);

        controladorCliente.iniciar();
    }
}