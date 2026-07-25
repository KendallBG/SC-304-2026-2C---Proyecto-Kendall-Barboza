package modelo.entidades;

import java.util.Objects;
import modelo.estructuras.cola.ColaDinamica;
import modelo.estructuras.lista.ListaDoble;

/**
 * Representa un centro de distribución dentro de LogiTrack.
 *
 * Cada centro mantiene:
 * - Una lista doble de paquetes pendientes.
 * - Una cola FIFO de paquetes pendientes de despacho.
 *
 * @author Kendall Barboza
 */
public class CentroDistribucion {

    private final int id;
    private String nombre;
    private String ciudad;

    private final ListaDoble<Paquete> paquetesPendientes;
    private final ColaDinamica<Paquete> colaDespacho;

    /**
     * Crea un nuevo centro de distribución.
     *
     * @param id identificador único
     * @param nombre nombre del centro
     * @param ciudad ciudad donde está ubicado
     */
    public CentroDistribucion(
            int id,
            String nombre,
            String ciudad) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "El ID del centro debe ser mayor que cero."
            );
        }

        this.id = id;
        setNombre(nombre);
        setCiudad(ciudad);

        paquetesPendientes = new ListaDoble<>();
        colaDespacho = new ColaDinamica<>();
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El nombre del centro es obligatorio."
            );
        }

        this.nombre = nombre.trim();
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        if (ciudad == null || ciudad.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La ciudad del centro es obligatoria."
            );
        }

        this.ciudad = ciudad.trim();
    }

    public ListaDoble<Paquete> getPaquetesPendientes() {
        return paquetesPendientes;
    }

    public ColaDinamica<Paquete> getColaDespacho() {
        return colaDespacho;
    }

    /**
     * Registra un paquete en las dos estructuras del centro:
     * lista doble y cola de despacho.
     *
     * @param paquete paquete que será registrado
     */
    public void registrarPaquete(Paquete paquete) {
        if (paquete == null) {
            throw new IllegalArgumentException(
                    "El paquete es obligatorio."
            );
        }

        if (!this.equals(paquete.getCentroOrigen())) {
            throw new IllegalArgumentException(
                    "Este centro no corresponde al origen del paquete."
            );
        }

        paquetesPendientes.insertarFinal(paquete);
        colaDespacho.encolar(paquete);
    }

    /**
     * Elimina un paquete de la lista de pendientes.
     *
     * @param paquete paquete que se desea eliminar
     * @return true si fue eliminado
     */
    public boolean eliminarPaquetePendiente(Paquete paquete) {
        return paquetesPendientes.eliminar(paquete);
    }

    /**
     * Indica si el centro tiene paquetes pendientes.
     *
     * @return true si existen paquetes
     */
    public boolean tienePaquetesPendientes() {
        return !paquetesPendientes.estaVacia();
    }

    @Override
    public String toString() {
        return id + " - " + nombre + " - " + ciudad;
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }

        if (!(objeto instanceof CentroDistribucion)) {
            return false;
        }

        CentroDistribucion otroCentro
                = (CentroDistribucion) objeto;

        return id == otroCentro.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}