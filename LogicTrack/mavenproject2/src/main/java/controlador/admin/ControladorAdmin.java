package controlador.admin;

import java.io.IOException;
import javax.swing.JOptionPane;
import modelo.SistemaLogicTrack;
import modelo.persistencia.GestorPersistencia;
import vista.admin.VentanaAdmin;
import vista.componentes.VentanaInicio;

/**
 * Controla el menú principal del rol administrador.
 *
 * @author Kendall Barboza
 */
public class ControladorAdmin {

    private final SistemaLogicTrack sistema;
    private final VentanaInicio ventanaInicio;
    private final VentanaAdmin vista;

    public ControladorAdmin(
            SistemaLogicTrack sistema,
            VentanaInicio ventanaInicio) {

        if (sistema == null) {
            throw new IllegalArgumentException(
                    "El sistema es obligatorio."
            );
        }

        if (ventanaInicio == null) {
            throw new IllegalArgumentException(
                    "La ventana inicial es obligatoria."
            );
        }

        this.sistema = sistema;
        this.ventanaInicio = ventanaInicio;
        this.vista = new VentanaAdmin();

        configurarEventos();
    }

    private void configurarEventos() {
        vista.getBotonCentros().addActionListener(
                evento -> abrirGestionCentros()
        );

        vista.getBotonPaquetes().addActionListener(
                evento -> abrirGestionPaquetes()
        );

        vista.getBotonDespacho().addActionListener(
                evento -> abrirDespacho()
        );

        vista.getBotonEntregas().addActionListener(
                evento -> abrirRegistroEntregas()
        );

        vista.getBotonHistorial().addActionListener(
                evento -> abrirHistorial()
        );

        vista.getBotonGuardar().addActionListener(
                evento -> guardarDatos()
        );

        vista.getBotonCargar().addActionListener(
                evento -> cargarDatos()
        );

        vista.getBotonCerrarSesion().addActionListener(
                evento -> cerrarSesion()
        );
    }

    public void iniciar() {
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }

    private void abrirGestionCentros() {
        ControladorCentros controlador
                = new ControladorCentros(
                        sistema,
                        vista
                );

        controlador.iniciar();
    }

    private void abrirGestionPaquetes() {
        ControladorPaquetes controlador
                = new ControladorPaquetes(
                        sistema,
                        vista
                );

        controlador.iniciar();
    }

    private void abrirDespacho() {
        ControladorDespacho controlador
                = new ControladorDespacho(
                        sistema,
                        vista
                );

        controlador.iniciar();
    }

    private void abrirRegistroEntregas() {
        ControladorEntregas controlador
                = new ControladorEntregas(
                        sistema,
                        vista
                );

        controlador.iniciar();
    }

    private void abrirHistorial() {
        ControladorHistorial controlador
                = new ControladorHistorial(
                        sistema,
                        vista
                );

        controlador.iniciar();
    }

    private void guardarDatos() {
        try {
            GestorPersistencia.guardar(sistema);

            JOptionPane.showMessageDialog(
                    vista,
                    "Los datos fueron guardados correctamente."
                    + System.lineSeparator()
                    + "Archivo: "
                    + GestorPersistencia.RUTA_PREDETERMINADA
                            .toAbsolutePath(),
                    "Guardado exitoso",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (IOException excepcion) {
            JOptionPane.showMessageDialog(
                    vista,
                    "No se pudieron guardar los datos."
                    + System.lineSeparator()
                    + excepcion.getMessage(),
                    "Error de guardado",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void cargarDatos() {
        if (!GestorPersistencia
                .existeArchivoPredeterminado()) {

            JOptionPane.showMessageDialog(
                    vista,
                    "Todavía no existe un archivo de datos guardado.",
                    "Archivo no encontrado",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(
                vista,
                "Los datos actuales serán reemplazados "
                + "por la información guardada."
                + System.lineSeparator()
                + "¿Desea continuar?",
                "Confirmar carga",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            SistemaLogicTrack sistemaCargado
                    = GestorPersistencia.cargar();

            sistema.reemplazarEstadoCon(
                    sistemaCargado
            );

            JOptionPane.showMessageDialog(
                    vista,
                    "Los datos fueron cargados correctamente."
                    + System.lineSeparator()
                    + "Centros: "
                    + sistema.getCentros().getTamanio()
                    + System.lineSeparator()
                    + "Paquetes: "
                    + sistema.getPaquetes().getTamanio()
                    + System.lineSeparator()
                    + "Transportistas: "
                    + sistema.getTransportistas().getTamanio()
                    + System.lineSeparator()
                    + "Entregas: "
                    + sistema.getHistorialEntregas()
                            .getTamanio(),
                    "Carga exitosa",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (IOException
                | IllegalArgumentException excepcion) {

            JOptionPane.showMessageDialog(
                    vista,
                    "No se pudieron cargar los datos."
                    + System.lineSeparator()
                    + excepcion.getMessage(),
                    "Error de carga",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void cerrarSesion() {
        vista.dispose();
        ventanaInicio.setLocationRelativeTo(null);
        ventanaInicio.setVisible(true);
    }

    public VentanaAdmin getVista() {
        return vista;
    }
}