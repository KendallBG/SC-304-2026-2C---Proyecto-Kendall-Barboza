package aplicacion;

import controlador.ControladorInicio;
import javax.swing.SwingUtilities;
import modelo.SistemaLogicTrack;
import vista.componentes.Estilos;
import vista.componentes.VentanaInicio;

/**
 * Punto de entrada de la aplicación LogiTrack.
 *
 * @author Kendall Barboza
 */
public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Estilos.aplicarLookAndFeel();

            SistemaLogicTrack sistema
                    = new SistemaLogicTrack();

            cargarDatosIniciales(sistema);

            VentanaInicio ventanaInicio
                    = new VentanaInicio();

            ControladorInicio controladorInicio
                    = new ControladorInicio(
                            sistema,
                            ventanaInicio
                    );

            controladorInicio.iniciar();
        });
    }

    /**
     * Carga centros iniciales para facilitar la demostración.
     *
     * Más adelante estos datos serán sustituidos por la carga
     * desde el archivo JSON.
     */
    private static void cargarDatosIniciales(
            SistemaLogicTrack sistema) {

        sistema.registrarCentro(
                1,
                "Centro San José",
                "San José"
        );

        sistema.registrarCentro(
                2,
                "Centro Heredia",
                "Heredia"
        );

        sistema.registrarCentro(
                3,
                "Centro Cartago",
                "Cartago"
        );
        sistema.registrarTransportista(
        1,
        "Carlos Ramírez"
);

        sistema.registrarTransportista(
        2,
        "Andrea Vargas"
);

        sistema.registrarTransportista(
        3,
        "Miguel Hernández"
);
    }
}