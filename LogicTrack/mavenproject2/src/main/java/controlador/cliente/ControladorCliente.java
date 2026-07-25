package controlador.cliente;

import javax.swing.JOptionPane;
import modelo.SistemaLogicTrack;
import vista.cliente.VentanaCliente;
import vista.componentes.VentanaInicio;

/**
 * Controla las consultas disponibles para el cliente.
 *
 * @author Kendall Barboza
 */
public class ControladorCliente {

    private final SistemaLogicTrack sistema;
    private final VentanaInicio ventanaInicio;
    private final VentanaCliente vista;

    public ControladorCliente(
            SistemaLogicTrack sistema,
            VentanaInicio ventanaInicio) {

        if (sistema == null || ventanaInicio == null) {
            throw new IllegalArgumentException(
                    "El sistema y la ventana inicial son obligatorios."
            );
        }

        this.sistema = sistema;
        this.ventanaInicio = ventanaInicio;
        this.vista = new VentanaCliente();

        configurarEventos();
    }

    private void configurarEventos() {
        vista.getBotonRastrear().addActionListener(
                evento -> rastrearPaquete()
        );

        vista.getBotonRutas().addActionListener(
                evento -> mostrarPendiente(
                        "Consulta de rutas"
                )
        );

        vista.getBotonRanking().addActionListener(
                evento -> mostrarPendiente(
                        "Ranking de transportistas"
                )
        );

        vista.getBotonHistorial().addActionListener(
                evento -> mostrarHistorial()
        );

        vista.getBotonCerrarSesion().addActionListener(
                evento -> cerrarSesion()
        );
    }

    public void iniciar() {
        vista.setVisible(true);
    }

    private void rastrearPaquete() {
        String entrada = JOptionPane.showInputDialog(
                vista,
                "Ingrese el ID del paquete:",
                "Rastreo de Paquetes",
                JOptionPane.QUESTION_MESSAGE
        );

        if (entrada == null) {
            return;
        }

        try {
            int id = Integer.parseInt(entrada.trim());

            var paquete = sistema.buscarPaquetePorId(id);

            if (paquete == null) {
                JOptionPane.showMessageDialog(
                        vista,
                        "No se encontró un paquete con ese ID.",
                        "Rastreo",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            JOptionPane.showMessageDialog(
                    vista,
                    paquete.toString(),
                    "Resultado del rastreo",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (NumberFormatException excepcion) {
            JOptionPane.showMessageDialog(
                    vista,
                    "Debe ingresar un número entero válido.",
                    "Dato inválido",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void mostrarHistorial() {
        JOptionPane.showMessageDialog(
                vista,
                sistema.consultarHistorial(),
                "Historial de Entregas",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void mostrarPendiente(String modulo) {
        JOptionPane.showMessageDialog(
                vista,
                modulo + " estará disponible en una fase posterior.",
                "LogiTrack",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void cerrarSesion() {
        vista.dispose();
        ventanaInicio.setLocationRelativeTo(null);
        ventanaInicio.setVisible(true);
    }
}