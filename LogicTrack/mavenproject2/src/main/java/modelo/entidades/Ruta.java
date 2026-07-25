package modelo.entidades;

/**
 * Representa una ruta no dirigida entre dos centros
 * de distribución.
 *
 * Debido a que la red logística utiliza un grafo no dirigido,
 * una ruta permite viajar en ambos sentidos.
 *
 * @author Kendall Barboza
 */
public class Ruta {

    private final CentroDistribucion centroA;
    private final CentroDistribucion centroB;
    private double distanciaKm;

    /**
     * Crea una ruta entre dos centros diferentes.
     *
     * @param centroA primer centro de la ruta
     * @param centroB segundo centro de la ruta
     * @param distanciaKm distancia entre los centros en kilómetros
     */
    public Ruta(
            CentroDistribucion centroA,
            CentroDistribucion centroB,
            double distanciaKm) {

        if (centroA == null || centroB == null) {
            throw new IllegalArgumentException(
                    "Los centros de la ruta son obligatorios."
            );
        }

        if (centroA.equals(centroB)) {
            throw new IllegalArgumentException(
                    "Una ruta debe conectar dos centros diferentes."
            );
        }

        this.centroA = centroA;
        this.centroB = centroB;
        setDistanciaKm(distanciaKm);
    }

    public CentroDistribucion getCentroA() {
        return centroA;
    }

    public CentroDistribucion getCentroB() {
        return centroB;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public void setDistanciaKm(double distanciaKm) {
        if (distanciaKm <= 0) {
            throw new IllegalArgumentException(
                    "La distancia debe ser mayor que cero."
            );
        }

        this.distanciaKm = distanciaKm;
    }

    /**
     * Indica si la ruta conecta los dos centros recibidos,
     * sin importar el orden.
     *
     * @param primerCentro primer centro que se desea verificar
     * @param segundoCentro segundo centro que se desea verificar
     * @return true si la ruta conecta ambos centros
     */
    public boolean conecta(
            CentroDistribucion primerCentro,
            CentroDistribucion segundoCentro) {

        if (primerCentro == null || segundoCentro == null) {
            return false;
        }

        boolean ordenDirecto
                = centroA.equals(primerCentro)
                && centroB.equals(segundoCentro);

        boolean ordenInverso
                = centroA.equals(segundoCentro)
                && centroB.equals(primerCentro);

        return ordenDirecto || ordenInverso;
    }

    @Override
    public String toString() {
        return centroA.getNombre()
                + " <-> "
                + centroB.getNombre()
                + " ("
                + distanciaKm
                + " km)";
    }
}