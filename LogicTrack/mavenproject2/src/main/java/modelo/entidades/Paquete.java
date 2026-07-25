package modelo.entidades;

import java.util.Objects;
import modelo.enums.EstadoPaquete;

/**
 * Representa un paquete gestionado por LogiTrack.
 *
 * Cada paquete nuevo recibe un identificador autogenerado
 * y comienza con el estado REGISTRADO.
 *
 * @author Kendall Barboza
 */
public class Paquete {

    private static int siguienteId = 1;

    private final int id;
    private String descripcion;
    private double peso;
    private CentroDistribucion centroOrigen;
    private CentroDistribucion centroDestino;
    private EstadoPaquete estado;
    private Transportista transportistaAsignado;

    /**
     * Constructor utilizado para registrar un paquete nuevo.
     *
     * El ID se genera automáticamente, el estado inicial es
     * REGISTRADO y todavía no existe un transportista asignado.
     *
     * @param descripcion descripción del contenido
     * @param peso peso del paquete en kilogramos
     * @param centroOrigen centro donde se registra el paquete
     * @param centroDestino centro de destino
     */
    public Paquete(
            String descripcion,
            double peso,
            CentroDistribucion centroOrigen,
            CentroDistribucion centroDestino) {

        validarDescripcion(descripcion);
        validarPeso(peso);
        validarCentros(centroOrigen, centroDestino);

        this.id = siguienteId;
        siguienteId++;

        this.descripcion = descripcion.trim();
        this.peso = peso;
        this.centroOrigen = centroOrigen;
        this.centroDestino = centroDestino;
        this.estado = EstadoPaquete.REGISTRADO;
        this.transportistaAsignado = null;
    }

    /**
     * Constructor utilizado al cargar un paquete desde un archivo.
     *
     * Permite conservar el ID, estado y transportista que tenía
     * el paquete antes de cerrar la aplicación.
     *
     * @param id identificador almacenado
     * @param descripcion descripción del paquete
     * @param peso peso del paquete
     * @param centroOrigen centro de origen
     * @param centroDestino centro de destino
     * @param estado estado actual
     * @param transportistaAsignado transportista asignado
     */
    public Paquete(
            int id,
            String descripcion,
            double peso,
            CentroDistribucion centroOrigen,
            CentroDistribucion centroDestino,
            EstadoPaquete estado,
            Transportista transportistaAsignado) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "El ID del paquete debe ser mayor que cero."
            );
        }

        validarDescripcion(descripcion);
        validarPeso(peso);
        validarCentros(centroOrigen, centroDestino);

        if (estado == null) {
            throw new IllegalArgumentException(
                    "El estado del paquete es obligatorio."
            );
        }

        this.id = id;
        this.descripcion = descripcion.trim();
        this.peso = peso;
        this.centroOrigen = centroOrigen;
        this.centroDestino = centroDestino;
        this.estado = estado;
        this.transportistaAsignado = transportistaAsignado;

        /*
         * Evita que se generen nuevos paquetes con IDs
         * que ya fueron cargados desde el archivo.
         */
        if (id >= siguienteId) {
            siguienteId = id + 1;
        }
    }

    private static void validarDescripcion(String descripcion) {
        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La descripción del paquete es obligatoria."
            );
        }
    }

    private static void validarPeso(double peso) {
        if (peso <= 0) {
            throw new IllegalArgumentException(
                    "El peso del paquete debe ser mayor que cero."
            );
        }
    }

    private static void validarCentros(
            CentroDistribucion centroOrigen,
            CentroDistribucion centroDestino) {

        if (centroOrigen == null) {
            throw new IllegalArgumentException(
                    "El centro de origen es obligatorio."
            );
        }

        if (centroDestino == null) {
            throw new IllegalArgumentException(
                    "El centro de destino es obligatorio."
            );
        }

        if (centroOrigen.equals(centroDestino)) {
            throw new IllegalArgumentException(
                    "El origen y el destino deben ser diferentes."
            );
        }
    }

    public int getId() {
        return id;
    }

    /*
     * No existe setId() porque el identificador es autogenerado
     * y no debe modificarse después.
     */

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        validarDescripcion(descripcion);
        this.descripcion = descripcion.trim();
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        validarPeso(peso);
        this.peso = peso;
    }

    public CentroDistribucion getCentroOrigen() {
        return centroOrigen;
    }

    public void setCentroOrigen(
            CentroDistribucion centroOrigen) {

        validarCentros(centroOrigen, centroDestino);
        this.centroOrigen = centroOrigen;
    }

    public CentroDistribucion getCentroDestino() {
        return centroDestino;
    }

    public void setCentroDestino(
            CentroDistribucion centroDestino) {

        validarCentros(centroOrigen, centroDestino);
        this.centroDestino = centroDestino;
    }

    public EstadoPaquete getEstado() {
        return estado;
    }

    public void setEstado(EstadoPaquete estado) {
        if (estado == null) {
            throw new IllegalArgumentException(
                    "El estado del paquete es obligatorio."
            );
        }

        this.estado = estado;
    }

    public Transportista getTransportistaAsignado() {
        return transportistaAsignado;
    }

    public void setTransportistaAsignado(
            Transportista transportistaAsignado) {

        this.transportistaAsignado = transportistaAsignado;
    }

    @Override
    public String toString() {
        return "Paquete #"
                + id
                + " - "
                + descripcion
                + " - "
                + estado;
    }

    /**
     * Dos paquetes se consideran iguales cuando tienen el mismo ID.
     *
     * @param objeto objeto que se desea comparar
     * @return true si ambos paquetes tienen el mismo ID
     */
    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }

        if (!(objeto instanceof Paquete)) {
            return false;
        }

        Paquete otroPaquete = (Paquete) objeto;
        return id == otroPaquete.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}