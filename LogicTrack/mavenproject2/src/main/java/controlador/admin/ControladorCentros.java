package controlador.admin;

import javax.swing.JOptionPane;
import modelo.SistemaLogicTrack;
import modelo.entidades.CentroDistribucion;
import modelo.estructuras.lista.ListaSimple;
import vista.admin.PanelCentros;
import vista.admin.VentanaAdmin;

/**
 * Controla las operaciones CRUD de centros de distribución.
 *
 * @author Kendall Barboza
 */
public class ControladorCentros {

    private final SistemaLogicTrack sistema;
    private final VentanaAdmin ventanaAdmin;
    private final PanelCentros vista;

    public ControladorCentros(
            SistemaLogicTrack sistema,
            VentanaAdmin ventanaAdmin) {

        if (sistema == null || ventanaAdmin == null) {
            throw new IllegalArgumentException(
                    "El sistema y la ventana administrativa son obligatorios."
            );
        }

        this.sistema = sistema;
        this.ventanaAdmin = ventanaAdmin;
        this.vista = new PanelCentros();

        configurarEventos();
        actualizarTabla();
    }

    private void configurarEventos() {
        vista.getBotonRegistrar().addActionListener(
                evento -> registrarCentro()
        );

        vista.getBotonActualizar().addActionListener(
                evento -> actualizarCentro()
        );

        vista.getBotonEliminar().addActionListener(
                evento -> eliminarCentro()
        );

        vista.getBotonLimpiar().addActionListener(
                evento -> vista.limpiarCampos()
        );

        vista.getBotonVolver().addActionListener(
                evento -> cerrarModulo()
        );

        vista.getTablaCentros()
                .getSelectionModel()
                .addListSelectionListener(
                        evento -> {

                            if (!evento.getValueIsAdjusting()) {
                                cargarCentroSeleccionado();
                            }
                        }
                );
    }

    public void iniciar() {
        ventanaAdmin.setVisible(false);
        vista.setLocationRelativeTo(ventanaAdmin);
        vista.setVisible(true);
    }

    private void registrarCentro() {
        try {
            int id = obtenerIdIngresado();
            String nombre = vista.getTextoNombre();
            String ciudad = vista.getTextoCiudad();

            sistema.registrarCentro(
                    id,
                    nombre,
                    ciudad
            );

            actualizarTabla();
            vista.limpiarCampos();

            JOptionPane.showMessageDialog(
                    vista,
                    "Centro registrado correctamente.",
                    "Registro exitoso",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (NumberFormatException excepcion) {
            mostrarError(
                    "El ID debe ser un número entero válido."
            );

        } catch (IllegalArgumentException excepcion) {
            mostrarError(excepcion.getMessage());
        }
    }

    private void actualizarCentro() {
        try {
            int id = obtenerIdIngresado();
            String nombre = vista.getTextoNombre();
            String ciudad = vista.getTextoCiudad();

            boolean actualizado = sistema.actualizarCentro(
                    id,
                    nombre,
                    ciudad
            );

            if (!actualizado) {
                mostrarAdvertencia(
                        "No existe un centro con el ID indicado."
                );
                return;
            }

            actualizarTabla();
            vista.limpiarCampos();

            JOptionPane.showMessageDialog(
                    vista,
                    "Centro actualizado correctamente.",
                    "Actualización exitosa",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (NumberFormatException excepcion) {
            mostrarError(
                    "El ID debe ser un número entero válido."
            );

        } catch (IllegalArgumentException excepcion) {
            mostrarError(excepcion.getMessage());
        }
    }

    private void eliminarCentro() {
        try {
            int id = obtenerIdIngresado();

            CentroDistribucion centro
                    = sistema.buscarCentroPorId(id);

            if (centro == null) {
                mostrarAdvertencia(
                        "No existe un centro con el ID indicado."
                );
                return;
            }

            int confirmacion = JOptionPane.showConfirmDialog(
                    vista,
                    "¿Desea eliminar el centro "
                    + centro.getNombre()
                    + "?",
                    "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

            if (confirmacion != JOptionPane.YES_OPTION) {
                return;
            }

            boolean eliminado = sistema.eliminarCentro(id);

            if (eliminado) {
                actualizarTabla();
                vista.limpiarCampos();

                JOptionPane.showMessageDialog(
                        vista,
                        "Centro eliminado correctamente.",
                        "Eliminación exitosa",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }

        } catch (NumberFormatException excepcion) {
            mostrarError(
                    "El ID debe ser un número entero válido."
            );

        } catch (IllegalStateException excepcion) {
            mostrarAdvertencia(excepcion.getMessage());
        }
    }

    private void cargarCentroSeleccionado() {
        int fila = vista.getFilaSeleccionada();

        if (fila < 0) {
            return;
        }

        Object id = vista.getValorTabla(fila, 0);
        Object nombre = vista.getValorTabla(fila, 1);
        Object ciudad = vista.getValorTabla(fila, 2);

        vista.setTextoId(String.valueOf(id));
        vista.setTextoNombre(String.valueOf(nombre));
        vista.setTextoCiudad(String.valueOf(ciudad));
    }

    private void actualizarTabla() {
        vista.limpiarTabla();

        ListaSimple<CentroDistribucion> centros
                = sistema.getCentros();

        for (int indice = 0;
                indice < centros.getTamanio();
                indice++) {

            CentroDistribucion centro
                    = centros.obtener(indice);

            vista.agregarFila(
                    centro.getId(),
                    centro.getNombre(),
                    centro.getCiudad()
            );
        }
    }

    private int obtenerIdIngresado() {
        String textoId = vista.getTextoId();

        if (textoId.isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe ingresar el ID del centro."
            );
        }

        return Integer.parseInt(textoId);
    }

    private void cerrarModulo() {
        vista.dispose();
        ventanaAdmin.setLocationRelativeTo(null);
        ventanaAdmin.setVisible(true);
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(
                vista,
                mensaje,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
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