package modelo.entidades;

import java.util.Objects;

/**
 * Representa un transportista encargado de trasladar
 * y entregar paquetes.
 *
 * @author Kendall Barboza
 */
public class Transportista {

    private final int id;
    private String nombre;
    private int entregasExitosas;

    /**
     * Crea un transportista nuevo sin entregas registradas.
     *
     * @param id identificador único del transportista
     * @param nombre nombre del transportista
     */
    public Transportista(int id, String nombre) {
        this(id, nombre, 0);
    }

    /**
     * Crea o reconstruye un transportista con una cantidad
     * determinada de entregas exitosas.
     *
     * Este constructor será útil al cargar los datos guardados.
     *
     * @param id identificador único del transportista
     * @param nombre nombre del transportista
     * @param entregasExitosas cantidad de entregas exitosas
     */
    public Transportista(
            int id,
            String nombre,
            int entregasExitosas) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "El ID del transportista debe ser mayor que cero."
            );
        }

        if (entregasExitosas < 0) {
            throw new IllegalArgumentException(
                    "Las entregas exitosas no pueden ser negativas."
            );
        }

        this.id = id;
        setNombre(nombre);
        this.entregasExitosas = entregasExitosas;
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
                    "El nombre del transportista es obligatorio."
            );
        }

        this.nombre = nombre.trim();
    }

    public int getEntregasExitosas() {
        return entregasExitosas;
    }

    /**
     * Incrementa en uno la cantidad de entregas exitosas.
     */
    public void incrementarEntregasExitosas() {
        entregasExitosas++;
    }

    @Override
    public String toString() {
        return nombre + " - Entregas exitosas: "
                + entregasExitosas;
    }

    /**
     * Dos transportistas se consideran iguales cuando tienen el mismo ID.
     *
     * @param objeto objeto que se desea comparar
     * @return true si ambos transportistas tienen el mismo ID
     */
    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }

        if (!(objeto instanceof Transportista)) {
            return false;
        }

        Transportista otroTransportista
                = (Transportista) objeto;

        return id == otroTransportista.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}