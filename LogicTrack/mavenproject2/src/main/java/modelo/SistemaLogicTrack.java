package modelo;

import modelo.entidades.CentroDistribucion;
import modelo.entidades.Entrega;
import modelo.entidades.Paquete;
import modelo.entidades.Transportista;
import modelo.enums.EstadoPaquete;
import modelo.enums.ResultadoEntrega;
import modelo.estructuras.cola.ColaDinamica;
import modelo.estructuras.lista.ListaSimple;
import modelo.estructuras.pila.PilaDinamica;

/**
 * Clase central del modelo de LogiTrack.
 *
 * Coordina las entidades y las estructuras de datos utilizadas
 * por el sistema. Los controladores se comunican con esta clase
 * para ejecutar las operaciones solicitadas desde la interfaz.
 *
 * @author Kendall Barboza
 */
public class SistemaLogicTrack {

    private final ListaSimple<CentroDistribucion> centros;
    private final ListaSimple<Paquete> paquetes;
    private final ListaSimple<Transportista> transportistas;
    private final PilaDinamica<Entrega> historialEntregas;

    /**
     * Crea un sistema LogiTrack vacío.
     */
    public SistemaLogicTrack() {
        centros = new ListaSimple<>();
        paquetes = new ListaSimple<>();
        transportistas = new ListaSimple<>();
        historialEntregas = new PilaDinamica<>();
    }

    // =========================================================
    // GESTIÓN DE CENTROS
    // =========================================================

    /**
     * Registra un nuevo centro de distribución.
     *
     * @param id identificador del centro
     * @param nombre nombre del centro
     * @param ciudad ciudad del centro
     * @return centro registrado
     */
    public CentroDistribucion registrarCentro(
            int id,
            String nombre,
            String ciudad) {

        if (buscarCentroPorId(id) != null) {
            throw new IllegalArgumentException(
                    "Ya existe un centro con el ID " + id + "."
            );
        }

        CentroDistribucion nuevoCentro
                = new CentroDistribucion(id, nombre, ciudad);

        centros.insertarFinal(nuevoCentro);

        return nuevoCentro;
    }

    /**
     * Busca un centro de distribución por ID.
     *
     * @param id identificador buscado
     * @return centro encontrado o null
     */
    public CentroDistribucion buscarCentroPorId(int id) {
        for (int indice = 0;
                indice < centros.getTamanio();
                indice++) {

            CentroDistribucion centro = centros.obtener(indice);

            if (centro.getId() == id) {
                return centro;
            }
        }

        return null;
    }

    /**
     * Actualiza el nombre y la ciudad de un centro.
     *
     * @param id identificador del centro
     * @param nuevoNombre nuevo nombre
     * @param nuevaCiudad nueva ciudad
     * @return true si el centro fue actualizado
     */
    public boolean actualizarCentro(
            int id,
            String nuevoNombre,
            String nuevaCiudad) {

        CentroDistribucion centro = buscarCentroPorId(id);

        if (centro == null) {
            return false;
        }

        centro.setNombre(nuevoNombre);
        centro.setCiudad(nuevaCiudad);

        return true;
    }

    /**
     * Elimina un centro únicamente cuando no posee paquetes pendientes.
     *
     * Política seleccionada para RF1:
     * se rechaza la eliminación si el centro tiene paquetes pendientes.
     *
     * @param id identificador del centro
     * @return true si el centro fue eliminado
     */
    public boolean eliminarCentro(int id) {
        CentroDistribucion centro = buscarCentroPorId(id);

        if (centro == null) {
            return false;
        }

        if (centro.tienePaquetesPendientes()) {
            throw new IllegalStateException(
                    "No se puede eliminar el centro porque tiene "
                    + "paquetes pendientes."
            );
        }

        return centros.eliminar(centro);
    }

    public ListaSimple<CentroDistribucion> getCentros() {
        return centros;
    }

    // =========================================================
    // GESTIÓN DE TRANSPORTISTAS
    // =========================================================

    /**
     * Registra un transportista nuevo.
     *
     * @param id identificador único
     * @param nombre nombre del transportista
     * @return transportista registrado
     */
    public Transportista registrarTransportista(
            int id,
            String nombre) {

        if (buscarTransportistaPorId(id) != null) {
            throw new IllegalArgumentException(
                    "Ya existe un transportista con el ID "
                    + id
                    + "."
            );
        }

        Transportista transportista
                = new Transportista(id, nombre);

        transportistas.insertarFinal(transportista);

        return transportista;
    }

    /**
     * Busca un transportista por ID.
     *
     * @param id identificador buscado
     * @return transportista encontrado o null
     */
    public Transportista buscarTransportistaPorId(int id) {
        for (int indice = 0;
                indice < transportistas.getTamanio();
                indice++) {

            Transportista transportista
                    = transportistas.obtener(indice);

            if (transportista.getId() == id) {
                return transportista;
            }
        }

        return null;
    }

    public ListaSimple<Transportista> getTransportistas() {
        return transportistas;
    }

    // =========================================================
    // GESTIÓN DE PAQUETES
    // =========================================================

    /**
     * Registra un paquete nuevo.
     *
     * El paquete se agrega simultáneamente a:
     * 1. La lista doble de paquetes del centro origen.
     * 2. La cola FIFO de despacho del centro origen.
     * 3. El catálogo global de paquetes del sistema.
     *
     * @param descripcion descripción del paquete
     * @param peso peso en kilogramos
     * @param idCentroOrigen identificador del centro origen
     * @param idCentroDestino identificador del centro destino
     * @return paquete registrado
     */
    public Paquete registrarPaquete(
            String descripcion,
            double peso,
            int idCentroOrigen,
            int idCentroDestino) {

        CentroDistribucion origen
                = buscarCentroPorId(idCentroOrigen);

        CentroDistribucion destino
                = buscarCentroPorId(idCentroDestino);

        if (origen == null) {
            throw new IllegalArgumentException(
                    "El centro de origen no existe."
            );
        }

        if (destino == null) {
            throw new IllegalArgumentException(
                    "El centro de destino no existe."
            );
        }

        Paquete paquete = new Paquete(
                descripcion,
                peso,
                origen,
                destino
        );

        origen.registrarPaquete(paquete);
        paquetes.insertarFinal(paquete);

        return paquete;
    }

    /**
     * Busca un paquete por ID en el catálogo global.
     *
     * @param idPaquete identificador buscado
     * @return paquete encontrado o null
     */
    public Paquete buscarPaquetePorId(int idPaquete) {
        for (int indice = 0;
                indice < paquetes.getTamanio();
                indice++) {

            Paquete paquete = paquetes.obtener(indice);

            if (paquete.getId() == idPaquete) {
                return paquete;
            }
        }

        return null;
    }

    /**
     * Actualiza la descripción y el peso de un paquete.
     *
     * Solamente se pueden actualizar paquetes cuyo estado sea
     * REGISTRADO.
     *
     * @param idPaquete identificador del paquete
     * @param nuevaDescripcion nueva descripción
     * @param nuevoPeso nuevo peso
     * @return true si el paquete fue actualizado
     */
    public boolean actualizarPaquete(
            int idPaquete,
            String nuevaDescripcion,
            double nuevoPeso) {

        Paquete paquete = buscarPaquetePorId(idPaquete);

        if (paquete == null) {
            return false;
        }

        if (paquete.getEstado() != EstadoPaquete.REGISTRADO) {
            throw new IllegalStateException(
                    "Solo pueden actualizarse paquetes registrados."
            );
        }

        paquete.setDescripcion(nuevaDescripcion);
        paquete.setPeso(nuevoPeso);

        return true;
    }

    /**
     * Elimina un paquete antes de su despacho.
     *
     * El paquete se elimina de:
     * 1. La lista doble del centro origen.
     * 2. La cola de despacho.
     * 3. El catálogo global de paquetes.
     *
     * @param idPaquete identificador del paquete
     * @return true si fue eliminado
     */
    public boolean eliminarPaquete(int idPaquete) {
        Paquete paquete = buscarPaquetePorId(idPaquete);

        if (paquete == null) {
            return false;
        }

        if (paquete.getEstado() != EstadoPaquete.REGISTRADO) {
            throw new IllegalStateException(
                    "Solo pueden eliminarse paquetes que no hayan "
                    + "sido despachados."
            );
        }

        CentroDistribucion centroOrigen
                = paquete.getCentroOrigen();

        boolean eliminadoLista
                = centroOrigen.eliminarPaquetePendiente(paquete);

        if (!eliminadoLista) {
            return false;
        }

        reconstruirColaSinPaquete(
                centroOrigen,
                idPaquete
        );

        paquetes.eliminar(paquete);

        return true;
    }

    /**
     * Reconstruye la cola de despacho excluyendo un paquete.
     *
     * @param centro centro propietario de la cola
     * @param idPaquete identificador que se debe excluir
     */
    private void reconstruirColaSinPaquete(
            CentroDistribucion centro,
            int idPaquete) {

        ColaDinamica<Paquete> colaTemporal
                = new ColaDinamica<>();

        while (!centro.getColaDespacho().estaVacia()) {
            Paquete paquete
                    = centro.getColaDespacho().desencolar();

            if (paquete.getId() != idPaquete) {
                colaTemporal.encolar(paquete);
            }
        }

        while (!colaTemporal.estaVacia()) {
            centro.getColaDespacho().encolar(
                    colaTemporal.desencolar()
            );
        }
    }

    /**
     * Retorna una descripción de todos los paquetes registrados.
     *
     * @return paquetes registrados
     */
    public String consultarPaquetes() {
        if (paquetes.estaVacia()) {
            return "No hay paquetes registrados.";
        }

        return paquetes.toString();
    }

    /**
     * Retorna los paquetes pendientes de todos los centros.
     *
     * @return paquetes pendientes
     */
    public String consultarPaquetesPendientes() {
        StringBuilder resultado = new StringBuilder();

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

                resultado.append(paquete)
                        .append(System.lineSeparator());
            }
        }

        if (resultado.length() == 0) {
            return "No hay paquetes pendientes.";
        }

        return resultado.toString();
    }

    public ListaSimple<Paquete> getPaquetes() {
        return paquetes;
    }

    // =========================================================
    // DESPACHO DE PAQUETES
    // =========================================================

    /**
     * Retorna el contenido no destructivo de la cola de despacho.
     *
     * @param idCentro identificador del centro
     * @return contenido de la cola en orden FIFO
     */
    public String consultarColaDespacho(int idCentro) {
        CentroDistribucion centro
                = buscarCentroPorId(idCentro);

        if (centro == null) {
            throw new IllegalArgumentException(
                    "El centro indicado no existe."
            );
        }

        return centro.getColaDespacho().toString();
    }

    /**
     * Desencola el siguiente paquete del centro.
     *
     * Asigna un transportista y cambia el estado del paquete
     * a EN_TRANSITO.
     *
     * La validación de conectividad mediante el grafo será
     * incorporada posteriormente.
     *
     * @param idCentro identificador del centro
     * @param transportista transportista asignado
     * @return paquete despachado
     */
    public Paquete despacharSiguientePaquete(
            int idCentro,
            Transportista transportista) {

        CentroDistribucion centro
                = buscarCentroPorId(idCentro);

        if (centro == null) {
            throw new IllegalArgumentException(
                    "El centro indicado no existe."
            );
        }

        if (transportista == null) {
            throw new IllegalArgumentException(
                    "El transportista es obligatorio."
            );
        }

        if (centro.getColaDespacho().estaVacia()) {
            throw new IllegalStateException(
                    "No existen paquetes pendientes de despacho."
            );
        }

        Paquete paquete
                = centro.getColaDespacho().desencolar();

        paquete.setTransportistaAsignado(transportista);
        paquete.setEstado(EstadoPaquete.EN_TRANSITO);

        return paquete;
    }

    // =========================================================
    // REGISTRO DE ENTREGAS
    // =========================================================

    /**
     * Registra una entrega exitosa o fallida.
     *
     * Si el resultado es ENTREGADO:
     * - Cambia el paquete a ENTREGADO.
     * - Elimina el paquete de la lista doble de pendientes.
     * - Incrementa las entregas exitosas del transportista.
     * - Apila la entrega en el historial.
     *
     * Si el resultado es FALLIDO:
     * - Cambia el paquete a FALLIDO.
     * - Vuelve a encolar el paquete.
     * - Apila la entrega en el historial.
     *
     * @param idPaquete identificador del paquete
     * @param resultado resultado de la entrega
     * @return entrega registrada
     */
    public Entrega registrarEntrega(
            int idPaquete,
            ResultadoEntrega resultado) {

        Paquete paquete = buscarPaquetePorId(idPaquete);

        if (paquete == null) {
            throw new IllegalArgumentException(
                    "No existe un paquete con el ID indicado."
            );
        }

        if (resultado == null) {
            throw new IllegalArgumentException(
                    "El resultado de la entrega es obligatorio."
            );
        }

        if (paquete.getEstado() != EstadoPaquete.EN_TRANSITO) {
            throw new IllegalStateException(
                    "El paquete debe estar en tránsito."
            );
        }

        Transportista transportista
                = paquete.getTransportistaAsignado();

        if (transportista == null) {
            throw new IllegalStateException(
                    "El paquete no tiene un transportista asignado."
            );
        }

        Entrega entrega = new Entrega(
                paquete,
                transportista,
                resultado
        );

        if (resultado == ResultadoEntrega.ENTREGADO) {
            paquete.setEstado(EstadoPaquete.ENTREGADO);

            paquete.getCentroOrigen()
                    .eliminarPaquetePendiente(paquete);

            transportista.incrementarEntregasExitosas();

        } else {
            paquete.setEstado(EstadoPaquete.FALLIDO);

            paquete.getCentroOrigen()
                    .getColaDespacho()
                    .encolar(paquete);
        }

        historialEntregas.apilar(entrega);

        return entrega;
    }

    /**
     * Retorna el historial en orden LIFO sin destruir la pila.
     *
     * @return historial más reciente primero
     */
    public String consultarHistorial() {
        return historialEntregas.toString();
    }

    public PilaDinamica<Entrega> getHistorialEntregas() {
        return historialEntregas;
    }
    
    /**
 * Busca recursivamente un paquete por ID dentro de las listas
 * dobles de paquetes asociadas a los centros.
 *
 * @param idPaquete identificador buscado
 * @return paquete encontrado o null
 */
public Paquete buscarPaqueteRecursivoPorId(int idPaquete) {
    if (idPaquete <= 0) {
        return null;
    }

    return buscarPaqueteEnCentrosRecursivo(
            0,
            idPaquete
    );
}

/**
 * Recorre recursivamente la lista de centros y delega
 * la búsqueda del paquete a la lista doble de cada centro.
 *
 * Caso base 1: se revisaron todos los centros.
 * Caso base 2: el paquete fue encontrado.
 * Caso recursivo: continuar con el siguiente centro.
 */
private Paquete buscarPaqueteEnCentrosRecursivo(
        int indiceCentro,
        int idPaquete) {

    if (indiceCentro >= centros.getTamanio()) {
        return null;
    }

    CentroDistribucion centro
            = centros.obtener(indiceCentro);

    Paquete encontrado
            = centro.getPaquetesPendientes()
                    .buscarRecursivo(
                            paquete -> paquete.getId()
                            == idPaquete
                    );

    if (encontrado != null) {
        return encontrado;
    }

    return buscarPaqueteEnCentrosRecursivo(
            indiceCentro + 1,
            idPaquete
    );
}

/**
 * Reemplaza el estado actual con los datos de otro sistema.
 *
 * Se conserva la misma instancia de SistemaLogicTrack para que
 * los controladores y vistas continúen trabajando correctamente.
 *
 * @param sistemaCargado sistema reconstruido desde el archivo JSON
 */
public void reemplazarEstadoCon(
        SistemaLogicTrack sistemaCargado) {

    if (sistemaCargado == null) {
        throw new IllegalArgumentException(
                "El sistema cargado es obligatorio."
        );
    }

    centros.limpiar();
    paquetes.limpiar();
    transportistas.limpiar();
    historialEntregas.limpiar();

    for (int indice = 0;
            indice < sistemaCargado.getCentros().getTamanio();
            indice++) {

        centros.insertarFinal(
                sistemaCargado.getCentros().obtener(indice)
        );
    }

    for (int indice = 0;
            indice < sistemaCargado.getPaquetes().getTamanio();
            indice++) {

        paquetes.insertarFinal(
                sistemaCargado.getPaquetes().obtener(indice)
        );
    }

    for (int indice = 0;
            indice < sistemaCargado.getTransportistas().getTamanio();
            indice++) {

        transportistas.insertarFinal(
                sistemaCargado.getTransportistas().obtener(indice)
        );
    }

    /*
     * La pila cargada está ordenada desde la entrega más reciente
     * hasta la más antigua. Se recorre en sentido inverso para
     * conservar exactamente el orden LIFO al volver a apilar.
     */
    for (int indice
            = sistemaCargado.getHistorialEntregas().getTamanio() - 1;
            indice >= 0;
            indice--) {

        historialEntregas.apilar(
                sistemaCargado.getHistorialEntregas()
                        .obtener(indice)
        );
    }
}

}