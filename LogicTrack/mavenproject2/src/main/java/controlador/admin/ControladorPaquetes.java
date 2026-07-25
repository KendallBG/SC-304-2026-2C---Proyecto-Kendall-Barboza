package controlador.admin;

import javax.swing.JOptionPane;
import modelo.SistemaLogicTrack;
import modelo.entidades.CentroDistribucion;
import modelo.entidades.Paquete;
import modelo.estructuras.lista.ListaSimple;
import vista.admin.PanelPaquetes;
import vista.admin.VentanaAdmin;

/**
 * Controla las operaciones de registro, actualización
 * y eliminación de paquetes.
 *
 * @author Kendall Barboza
 */
public class ControladorPaquetes {

    private final SistemaLogicTrack sistema;
    private final VentanaAdmin ventanaAdmin;
    private final PanelPaquetes vista;

    public ControladorPaquetes(
            SistemaLogicTrack sistema,
            VentanaAdmin ventanaAdmin) {

        if (sistema == null || ventanaAdmin == null) {
            throw new IllegalArgumentException(
                    "El sistema y la ventana administrativa son obligatorios."
            );
        }

        this.sistema = sistema;
        this.ventanaAdmin = ventanaAdmin;
        this.vista = new PanelPaquetes();

        cargarCentros();
        configurarEventos();
        actualizarTabla();
        iniciarNavegacionCentro();
    }

    private void configurarEventos() {
        vista.getBotonRegistrar().addActionListener(
                evento -> registrarPaquete()
        );

        vista.getBotonActualizar().addActionListener(
                evento -> actualizarPaquete()
        );

        vista.getBotonEliminar().addActionListener(
                evento -> eliminarPaquete()
        );

        vista.getBotonLimpiar().addActionListener(
                evento -> vista.limpiarCampos()
        );

        vista.getBotonVolver().addActionListener(
                evento -> cerrarModulo()
        );

        vista.getTablaPaquetes()
                .getSelectionModel()
                .addListSelectionListener(
                        evento -> {
                            if (!evento.getValueIsAdjusting()) {
                                cargarPaqueteSeleccionado();
                            }
                        }
                );
        vista.getBotonAnterior().addActionListener(
        evento -> mostrarAnterior()
);

vista.getBotonSiguiente().addActionListener(
        evento -> mostrarSiguiente()
);

vista.getBotonBuscar().addActionListener(
        evento -> buscarRecursivamente()
);

vista.getComboCentroNavegacion().addActionListener(
        evento -> iniciarNavegacionCentro()
);
    }

    public void iniciar() {
        ventanaAdmin.setVisible(false);
        vista.setLocationRelativeTo(ventanaAdmin);
        vista.setVisible(true);
    }

    private void cargarCentros() {
        vista.limpiarCombosCentros();

        ListaSimple<CentroDistribucion> centros
                = sistema.getCentros();

        for (int indice = 0;
                indice < centros.getTamanio();
                indice++) {

            vista.agregarCentroACombos(
                    centros.obtener(indice)
            );
        }

        vista.limpiarCampos();
    }

    private void registrarPaquete() {
        try {
            CentroDistribucion origen
                    = vista.getCentroOrigenSeleccionado();

            CentroDistribucion destino
                    = vista.getCentroDestinoSeleccionado();

            if (origen == null || destino == null) {
                throw new IllegalArgumentException(
                        "Debe seleccionar los centros de origen y destino."
                );
            }

            double peso = obtenerPesoIngresado();

            Paquete paquete = sistema.registrarPaquete(
                    vista.getTextoDescripcion(),
                    peso,
                    origen.getId(),
                    destino.getId()
            );

            actualizarTabla();
            vista.limpiarCampos();

            JOptionPane.showMessageDialog(
                    vista,
                    "Paquete registrado con el ID "
                    + paquete.getId()
                    + ".",
                    "Registro exitoso",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (NumberFormatException excepcion) {
            mostrarError(
                    "El peso debe ser un número válido."
            );

        } catch (IllegalArgumentException excepcion) {
            mostrarError(excepcion.getMessage());
        }
    }

    private void actualizarPaquete() {
        int fila = vista.getFilaSeleccionada();

        if (fila < 0) {
            mostrarAdvertencia(
                    "Seleccione un paquete de la tabla."
            );
            return;
        }

        try {
            int idPaquete = obtenerIdSeleccionado();
            double peso = obtenerPesoIngresado();

            boolean actualizado
                    = sistema.actualizarPaquete(
                            idPaquete,
                            vista.getTextoDescripcion(),
                            peso
                    );

            if (!actualizado) {
                mostrarAdvertencia(
                        "No se encontró el paquete seleccionado."
                );
                return;
            }

            actualizarTabla();
            vista.limpiarCampos();

            JOptionPane.showMessageDialog(
                    vista,
                    "Paquete actualizado correctamente.",
                    "Actualización exitosa",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (NumberFormatException excepcion) {
            mostrarError(
                    "El peso debe ser un número válido."
            );

        } catch (IllegalArgumentException | IllegalStateException excepcion) {
            mostrarError(excepcion.getMessage());
        }
    }

    private void eliminarPaquete() {
        int fila = vista.getFilaSeleccionada();

        if (fila < 0) {
            mostrarAdvertencia(
                    "Seleccione un paquete de la tabla."
            );
            return;
        }

        try {
            int idPaquete = obtenerIdSeleccionado();

            int confirmacion = JOptionPane.showConfirmDialog(
                    vista,
                    "¿Desea eliminar el paquete #"
                    + idPaquete
                    + "?",
                    "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

            if (confirmacion != JOptionPane.YES_OPTION) {
                return;
            }

            boolean eliminado
                    = sistema.eliminarPaquete(idPaquete);

            if (!eliminado) {
                mostrarAdvertencia(
                        "No se encontró el paquete seleccionado."
                );
                return;
            }

            actualizarTabla();
            vista.limpiarCampos();

            JOptionPane.showMessageDialog(
                    vista,
                    "Paquete eliminado correctamente.",
                    "Eliminación exitosa",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (IllegalStateException excepcion) {
            mostrarAdvertencia(excepcion.getMessage());
        }
    }

    private void cargarPaqueteSeleccionado() {
        int fila = vista.getFilaSeleccionada();

        if (fila < 0) {
            return;
        }

        int id = Integer.parseInt(
                String.valueOf(
                        vista.getValorTabla(fila, 0)
                )
        );

        Paquete paquete
                = sistema.buscarPaquetePorId(id);

        if (paquete == null) {
            return;
        }

        vista.setTextoId(
                String.valueOf(paquete.getId())
        );

        vista.setTextoDescripcion(
                paquete.getDescripcion()
        );

        vista.setTextoPeso(
                String.valueOf(paquete.getPeso())
        );

        vista.seleccionarCentroOrigen(
                paquete.getCentroOrigen()
        );

        vista.seleccionarCentroDestino(
                paquete.getCentroDestino()
        );
    }

    private void actualizarTabla() {
        vista.limpiarTabla();

        ListaSimple<CentroDistribucion> centros
                = sistema.getCentros();

        for (int indiceCentro = 0;
                indiceCentro < centros.getTamanio();
                indiceCentro++) {

            CentroDistribucion centro
                    = centros.obtener(indiceCentro);

            for (int indicePaquete = 0;
                    indicePaquete
                    < centro.getPaquetesPendientes().getTamanio();
                    indicePaquete++) {

                Paquete paquete
                        = centro.getPaquetesPendientes()
                                .obtener(indicePaquete);

                vista.agregarFila(
                        paquete.getId(),
                        paquete.getDescripcion(),
                        paquete.getPeso(),
                        paquete.getCentroOrigen().getNombre(),
                        paquete.getCentroDestino().getNombre(),
                        paquete.getEstado().name()
                );
            }
        }
    }

    private double obtenerPesoIngresado() {
        String textoPeso = vista.getTextoPeso();

        if (textoPeso.isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe ingresar el peso del paquete."
            );
        }

        return Double.parseDouble(
                textoPeso.replace(",", ".")
        );
    }

    private int obtenerIdSeleccionado() {
        int fila = vista.getFilaSeleccionada();

        return Integer.parseInt(
                String.valueOf(
                        vista.getValorTabla(fila, 0)
                )
        );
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
    
    private void iniciarNavegacionCentro() {
    CentroDistribucion centro
            = vista.getCentroNavegacionSeleccionado();

    if (centro == null
            || centro.getPaquetesPendientes().estaVacia()) {

        vista.setTextoPosicion("Sin paquetes");
        return;
    }

    Paquete paquete
            = centro.getPaquetesPendientes()
                    .irAlPrimero();

    mostrarPaqueteNavegado(
            centro,
            paquete
    );
}

private void mostrarAnterior() {
    CentroDistribucion centro
            = vista.getCentroNavegacionSeleccionado();

    if (centro == null
            || centro.getPaquetesPendientes().estaVacia()) {

        mostrarAdvertencia(
                "El centro no tiene paquetes pendientes."
        );
        return;
    }

    Paquete paquete
            = centro.getPaquetesPendientes()
                    .anterior();

    mostrarPaqueteNavegado(
            centro,
            paquete
    );
}

private void mostrarSiguiente() {
    CentroDistribucion centro
            = vista.getCentroNavegacionSeleccionado();

    if (centro == null
            || centro.getPaquetesPendientes().estaVacia()) {

        mostrarAdvertencia(
                "El centro no tiene paquetes pendientes."
        );
        return;
    }

    Paquete paquete
            = centro.getPaquetesPendientes()
                    .siguiente();

    mostrarPaqueteNavegado(
            centro,
            paquete
    );
}

private void mostrarPaqueteNavegado(
        CentroDistribucion centro,
        Paquete paquete) {

    if (paquete == null) {
        vista.setTextoPosicion("Sin paquetes");
        return;
    }

    vista.cargarDatosPaquete(
            paquete.getId(),
            paquete.getDescripcion(),
            paquete.getPeso(),
            paquete.getCentroOrigen(),
            paquete.getCentroDestino()
    );

    vista.seleccionarFilaPorId(
            paquete.getId()
    );

    int posicion = obtenerPosicionPaquete(
            centro,
            paquete
    );

    vista.setTextoPosicion(
            posicion
            + " de "
            + centro.getPaquetesPendientes()
                    .getTamanio()
    );
}

private int obtenerPosicionPaquete(
        CentroDistribucion centro,
        Paquete paquete) {

    for (int indice = 0;
            indice
            < centro.getPaquetesPendientes().getTamanio();
            indice++) {

        if (centro.getPaquetesPendientes()
                .obtener(indice)
                .equals(paquete)) {

            return indice + 1;
        }
    }

    return 0;
}

private void buscarRecursivamente() {
    String textoId = vista.getTextoBusquedaId();

    if (textoId.isEmpty()) {
        mostrarAdvertencia(
                "Ingrese el ID que desea buscar."
        );
        return;
    }

    try {
        int id = Integer.parseInt(textoId);

        Paquete paquete
                = sistema.buscarPaqueteRecursivoPorId(id);

        if (paquete == null) {
            mostrarAdvertencia(
                    "No se encontró un paquete pendiente "
                    + "con el ID "
                    + id
                    + "."
            );
            return;
        }

        vista.cargarDatosPaquete(
                paquete.getId(),
                paquete.getDescripcion(),
                paquete.getPeso(),
                paquete.getCentroOrigen(),
                paquete.getCentroDestino()
        );

        vista.seleccionarFilaPorId(
                paquete.getId()
        );

        JOptionPane.showMessageDialog(
                vista,
                "Paquete encontrado mediante búsqueda recursiva.",
                "Búsqueda exitosa",
                JOptionPane.INFORMATION_MESSAGE
        );

    } catch (NumberFormatException excepcion) {
        mostrarError(
                "El ID debe ser un número entero válido."
        );
    }
}
}