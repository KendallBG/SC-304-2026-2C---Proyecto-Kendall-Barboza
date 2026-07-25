package modelo.entidades;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import modelo.enums.ResultadoEntrega;

/**
 * Representa el registro histórico de una entrega.
 *
 * @author Kendall Barboza
 */
public class Entrega {

    private static final DateTimeFormatter FORMATO_FECHA
            = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final Paquete paquete;
    private final Transportista transportista;
    private final LocalDateTime fechaHora;
    private final ResultadoEntrega resultado;

    /**
     * Registra una entrega utilizando la fecha y hora actuales.
     *
     * @param paquete paquete entregado o fallido
     * @param transportista transportista responsable
     * @param resultado resultado de la entrega
     */
    public Entrega(
            Paquete paquete,
            Transportista transportista,
            ResultadoEntrega resultado) {

        this(
                paquete,
                transportista,
                LocalDateTime.now(),
                resultado
        );
    }

    /**
     * Crea o reconstruye una entrega con una fecha específica.
     *
     * Este constructor será utilizado al cargar el historial
     * desde un archivo.
     *
     * @param paquete paquete relacionado
     * @param transportista transportista responsable
     * @param fechaHora fecha y hora del registro
     * @param resultado resultado de la entrega
     */
    public Entrega(
            Paquete paquete,
            Transportista transportista,
            LocalDateTime fechaHora,
            ResultadoEntrega resultado) {

        if (paquete == null) {
            throw new IllegalArgumentException(
                    "El paquete de la entrega es obligatorio."
            );
        }

        if (transportista == null) {
            throw new IllegalArgumentException(
                    "El transportista de la entrega es obligatorio."
            );
        }

        if (fechaHora == null) {
            throw new IllegalArgumentException(
                    "La fecha y hora son obligatorias."
            );
        }

        if (resultado == null) {
            throw new IllegalArgumentException(
                    "El resultado de la entrega es obligatorio."
            );
        }

        this.paquete = paquete;
        this.transportista = transportista;
        this.fechaHora = fechaHora;
        this.resultado = resultado;
    }

    public Paquete getPaquete() {
        return paquete;
    }

    public Transportista getTransportista() {
        return transportista;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public ResultadoEntrega getResultado() {
        return resultado;
    }

    @Override
    public String toString() {
        return "Paquete #"
                + paquete.getId()
                + " - "
                + resultado
                + " - "
                + transportista.getNombre()
                + " - "
                + fechaHora.format(FORMATO_FECHA);
    }
}