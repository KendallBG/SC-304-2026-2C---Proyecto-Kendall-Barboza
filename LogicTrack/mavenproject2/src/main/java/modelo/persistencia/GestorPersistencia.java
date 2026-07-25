package modelo.persistencia;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;
import modelo.SistemaLogicTrack;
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
 * Gestiona el guardado y la carga del estado completo de LogiTrack.
 *
 * La persistencia se realiza en formato JSON de manera manual,
 * sin utilizar Gson, Jackson ni otras librerías externas.
 *
 * @author Kendall Barboza
 */
public final class GestorPersistencia {

    /**
     * Ruta predeterminada del archivo de datos.
     */
    public static final Path RUTA_PREDETERMINADA
            = Paths.get("datos", "logitrack.json");

    private GestorPersistencia() {
    }

    /**
     * Guarda el sistema utilizando la ruta predeterminada.
     *
     * @param sistema sistema que se desea guardar
     * @throws IOException si ocurre un error al escribir el archivo
     */
    public static void guardar(
            SistemaLogicTrack sistema) throws IOException {

        guardar(sistema, RUTA_PREDETERMINADA);
    }

    /**
     * Guarda el estado completo del sistema en un archivo JSON.
     *
     * @param sistema sistema que se desea guardar
     * @param ruta ruta del archivo
     * @throws IOException si ocurre un error de escritura
     */
    public static void guardar(
            SistemaLogicTrack sistema,
            Path ruta) throws IOException {

        if (sistema == null) {
            throw new IllegalArgumentException(
                    "El sistema que se desea guardar es obligatorio."
            );
        }

        if (ruta == null) {
            throw new IllegalArgumentException(
                    "La ruta del archivo es obligatoria."
            );
        }

        Path carpetaPadre = ruta.getParent();

        if (carpetaPadre != null) {
            Files.createDirectories(carpetaPadre);
        }

        String json = convertirSistemaAJson(sistema);

        Files.writeString(
                ruta,
                json,
                StandardCharsets.UTF_8
        );
    }

    /**
     * Carga el sistema desde la ruta predeterminada.
     *
     * @return sistema reconstruido
     * @throws IOException si ocurre un error de lectura
     */
    public static SistemaLogicTrack cargar() throws IOException {
        return cargar(RUTA_PREDETERMINADA);
    }

    /**
     * Reconstruye el estado completo del sistema desde un archivo JSON.
     *
     * @param ruta ruta del archivo
     * @return sistema reconstruido
     * @throws IOException si ocurre un error de lectura
     */
    public static SistemaLogicTrack cargar(
            Path ruta) throws IOException {

        if (ruta == null) {
            throw new IllegalArgumentException(
                    "La ruta del archivo es obligatoria."
            );
        }

        if (!Files.exists(ruta)) {
            throw new IOException(
                    "El archivo de datos no existe: "
                    + ruta.toAbsolutePath()
            );
        }

        String json = Files.readString(
                ruta,
                StandardCharsets.UTF_8
        );

        if (json == null || json.isBlank()) {
            throw new IOException(
                    "El archivo de datos está vacío."
            );
        }

        return reconstruirSistema(json);
    }

    /**
     * Indica si existe el archivo predeterminado.
     *
     * @return true si el archivo existe
     */
    public static boolean existeArchivoPredeterminado() {
        return Files.exists(RUTA_PREDETERMINADA);
    }

    /**
     * Convierte el sistema completo a formato JSON.
     */
    private static String convertirSistemaAJson(
            SistemaLogicTrack sistema) {

        StringBuilder json = new StringBuilder();

        json.append("{")
                .append(System.lineSeparator());

        agregarCentrosJson(json, sistema);
        json.append(",")
                .append(System.lineSeparator());

        agregarTransportistasJson(json, sistema);
        json.append(",")
                .append(System.lineSeparator());

        agregarPaquetesJson(json, sistema);
        json.append(",")
                .append(System.lineSeparator());

        agregarEntregasJson(json, sistema);

        json.append(System.lineSeparator())
                .append("}");

        return json.toString();
    }

    /**
     * Agrega los centros y sus colas de despacho al JSON.
     */
    private static void agregarCentrosJson(
            StringBuilder json,
            SistemaLogicTrack sistema) {

        json.append("  \"centros\": [")
                .append(System.lineSeparator());

        ListaSimple<CentroDistribucion> centros
                = sistema.getCentros();

        for (int indice = 0;
                indice < centros.getTamanio();
                indice++) {

            CentroDistribucion centro
                    = centros.obtener(indice);

            json.append("    {")
                    .append(System.lineSeparator());

            json.append("      ")
                    .append(ConversorJson.propiedadNumero(
                            "id",
                            centro.getId()
                    ))
                    .append(",")
                    .append(System.lineSeparator());

            json.append("      ")
                    .append(ConversorJson.propiedadTexto(
                            "nombre",
                            centro.getNombre()
                    ))
                    .append(",")
                    .append(System.lineSeparator());

            json.append("      ")
                    .append(ConversorJson.propiedadTexto(
                            "ciudad",
                            centro.getCiudad()
                    ))
                    .append(",")
                    .append(System.lineSeparator());

            json.append("      \"colaDespacho\": ");

            agregarIdsCola(
                    json,
                    centro.getColaDespacho()
            );

            json.append(System.lineSeparator())
                    .append("    }");

            if (indice < centros.getTamanio() - 1) {
                json.append(",");
            }

            json.append(System.lineSeparator());
        }

        json.append("  ]");
    }

    /**
     * Agrega al JSON los IDs de los paquetes de una cola FIFO.
     */
    private static void agregarIdsCola(
            StringBuilder json,
            ColaDinamica<Paquete> cola) {

        json.append("[");

        for (int indice = 0;
                indice < cola.getTamanio();
                indice++) {

            Paquete paquete = cola.obtener(indice);

            json.append(paquete.getId());

            if (indice < cola.getTamanio() - 1) {
                json.append(", ");
            }
        }

        json.append("]");
    }

    /**
     * Agrega los transportistas al JSON.
     */
    private static void agregarTransportistasJson(
            StringBuilder json,
            SistemaLogicTrack sistema) {

        json.append("  \"transportistas\": [")
                .append(System.lineSeparator());

        ListaSimple<Transportista> transportistas
                = sistema.getTransportistas();

        for (int indice = 0;
                indice < transportistas.getTamanio();
                indice++) {

            Transportista transportista
                    = transportistas.obtener(indice);

            json.append("    {")
                    .append(System.lineSeparator());

            json.append("      ")
                    .append(ConversorJson.propiedadNumero(
                            "id",
                            transportista.getId()
                    ))
                    .append(",")
                    .append(System.lineSeparator());

            json.append("      ")
                    .append(ConversorJson.propiedadTexto(
                            "nombre",
                            transportista.getNombre()
                    ))
                    .append(",")
                    .append(System.lineSeparator());

            json.append("      ")
                    .append(ConversorJson.propiedadNumero(
                            "entregasExitosas",
                            transportista.getEntregasExitosas()
                    ))
                    .append(System.lineSeparator());

            json.append("    }");

            if (indice < transportistas.getTamanio() - 1) {
                json.append(",");
            }

            json.append(System.lineSeparator());
        }

        json.append("  ]");
    }

    /**
     * Agrega todos los paquetes al JSON.
     */
    private static void agregarPaquetesJson(
            StringBuilder json,
            SistemaLogicTrack sistema) {

        json.append("  \"paquetes\": [")
                .append(System.lineSeparator());

        ListaSimple<Paquete> paquetes
                = sistema.getPaquetes();

        for (int indice = 0;
                indice < paquetes.getTamanio();
                indice++) {

            Paquete paquete = paquetes.obtener(indice);

            Integer idTransportista = null;

            if (paquete.getTransportistaAsignado() != null) {
                idTransportista
                        = paquete.getTransportistaAsignado().getId();
            }

            json.append("    {")
                    .append(System.lineSeparator());

            json.append("      ")
                    .append(ConversorJson.propiedadNumero(
                            "id",
                            paquete.getId()
                    ))
                    .append(",")
                    .append(System.lineSeparator());

            json.append("      ")
                    .append(ConversorJson.propiedadTexto(
                            "descripcion",
                            paquete.getDescripcion()
                    ))
                    .append(",")
                    .append(System.lineSeparator());

            json.append("      ")
                    .append(ConversorJson.propiedadNumero(
                            "peso",
                            paquete.getPeso()
                    ))
                    .append(",")
                    .append(System.lineSeparator());

            json.append("      ")
                    .append(ConversorJson.propiedadNumero(
                            "idOrigen",
                            paquete.getCentroOrigen().getId()
                    ))
                    .append(",")
                    .append(System.lineSeparator());

            json.append("      ")
                    .append(ConversorJson.propiedadNumero(
                            "idDestino",
                            paquete.getCentroDestino().getId()
                    ))
                    .append(",")
                    .append(System.lineSeparator());

            json.append("      ")
                    .append(ConversorJson.propiedadTexto(
                            "estado",
                            paquete.getEstado().name()
                    ))
                    .append(",")
                    .append(System.lineSeparator());

            json.append("      ")
                    .append(ConversorJson.propiedadNumero(
                            "idTransportista",
                            idTransportista
                    ))
                    .append(System.lineSeparator());

            json.append("    }");

            if (indice < paquetes.getTamanio() - 1) {
                json.append(",");
            }

            json.append(System.lineSeparator());
        }

        json.append("  ]");
    }

    /**
     * Agrega el historial de entregas al JSON.
     *
     * Las entregas se escriben desde la cima hasta la base
     * de la pila, es decir, de la más reciente a la más antigua.
     */
    private static void agregarEntregasJson(
            StringBuilder json,
            SistemaLogicTrack sistema) {

        json.append("  \"entregas\": [")
                .append(System.lineSeparator());

        PilaDinamica<Entrega> historial
                = sistema.getHistorialEntregas();

        for (int indice = 0;
                indice < historial.getTamanio();
                indice++) {

            Entrega entrega = historial.obtener(indice);

            json.append("    {")
                    .append(System.lineSeparator());

            json.append("      ")
                    .append(ConversorJson.propiedadNumero(
                            "idPaquete",
                            entrega.getPaquete().getId()
                    ))
                    .append(",")
                    .append(System.lineSeparator());

            json.append("      ")
                    .append(ConversorJson.propiedadNumero(
                            "idTransportista",
                            entrega.getTransportista().getId()
                    ))
                    .append(",")
                    .append(System.lineSeparator());

            json.append("      ")
                    .append(ConversorJson.propiedadTexto(
                            "fechaHora",
                            entrega.getFechaHora().toString()
                    ))
                    .append(",")
                    .append(System.lineSeparator());

            json.append("      ")
                    .append(ConversorJson.propiedadTexto(
                            "resultado",
                            entrega.getResultado().name()
                    ))
                    .append(System.lineSeparator());

            json.append("    }");

            if (indice < historial.getTamanio() - 1) {
                json.append(",");
            }

            json.append(System.lineSeparator());
        }

        json.append("  ]");
    }

    /**
     * Reconstruye todas las estructuras del sistema.
     */
    private static SistemaLogicTrack reconstruirSistema(
            String json) {

        SistemaLogicTrack sistema
                = new SistemaLogicTrack();

        cargarCentros(json, sistema);
        cargarTransportistas(json, sistema);
        cargarPaquetes(json, sistema);
        reconstruirColas(json, sistema);
        cargarEntregas(json, sistema);

        return sistema;
    }

    /**
     * Reconstruye la lista simple de centros.
     */
    private static void cargarCentros(
            String json,
            SistemaLogicTrack sistema) {

        String contenido
                = ConversorJson.obtenerContenidoArreglo(
                        json,
                        "centros"
                );

        List<String> objetos
                = ConversorJson.separarObjetos(contenido);

        for (String objeto : objetos) {
            int id = ConversorJson.obtenerEntero(
                    objeto,
                    "id"
            );

            String nombre = ConversorJson.obtenerTexto(
                    objeto,
                    "nombre"
            );

            String ciudad = ConversorJson.obtenerTexto(
                    objeto,
                    "ciudad"
            );

            sistema.registrarCentro(
                    id,
                    nombre,
                    ciudad
            );
        }
    }

    /**
     * Reconstruye la lista de transportistas.
     */
    private static void cargarTransportistas(
            String json,
            SistemaLogicTrack sistema) {

        String contenido
                = ConversorJson.obtenerContenidoArreglo(
                        json,
                        "transportistas"
                );

        List<String> objetos
                = ConversorJson.separarObjetos(contenido);

        for (String objeto : objetos) {
            int id = ConversorJson.obtenerEntero(
                    objeto,
                    "id"
            );

            String nombre = ConversorJson.obtenerTexto(
                    objeto,
                    "nombre"
            );

            int entregasExitosas
                    = ConversorJson.obtenerEntero(
                            objeto,
                            "entregasExitosas"
                    );

            Transportista transportista
                    = new Transportista(
                            id,
                            nombre,
                            entregasExitosas
                    );

            sistema.getTransportistas()
                    .insertarFinal(transportista);
        }
    }

    /**
     * Reconstruye el catálogo global de paquetes y las listas
     * dobles de paquetes pendientes de cada centro.
     */
    private static void cargarPaquetes(
            String json,
            SistemaLogicTrack sistema) {

        String contenido
                = ConversorJson.obtenerContenidoArreglo(
                        json,
                        "paquetes"
                );

        List<String> objetos
                = ConversorJson.separarObjetos(contenido);

        for (String objeto : objetos) {
            int id = ConversorJson.obtenerEntero(
                    objeto,
                    "id"
            );

            String descripcion
                    = ConversorJson.obtenerTexto(
                            objeto,
                            "descripcion"
                    );

            double peso
                    = ConversorJson.obtenerDecimal(
                            objeto,
                            "peso"
                    );

            int idOrigen
                    = ConversorJson.obtenerEntero(
                            objeto,
                            "idOrigen"
                    );

            int idDestino
                    = ConversorJson.obtenerEntero(
                            objeto,
                            "idDestino"
                    );

            String estadoTexto
                    = ConversorJson.obtenerTexto(
                            objeto,
                            "estado"
                    );

            String idTransportistaCrudo
                    = obtenerValorOpcional(
                            objeto,
                            "idTransportista"
                    );

            CentroDistribucion origen
                    = sistema.buscarCentroPorId(idOrigen);

            CentroDistribucion destino
                    = sistema.buscarCentroPorId(idDestino);

            Transportista transportista = null;

            if (idTransportistaCrudo != null
                    && !idTransportistaCrudo.equals("null")) {

                int idTransportista
                        = Integer.parseInt(
                                idTransportistaCrudo
                        );

                transportista
                        = sistema.buscarTransportistaPorId(
                                idTransportista
                        );
            }

            EstadoPaquete estado
                    = EstadoPaquete.valueOf(estadoTexto);

            Paquete paquete = new Paquete(
                    id,
                    descripcion,
                    peso,
                    origen,
                    destino,
                    estado,
                    transportista
            );

            sistema.getPaquetes()
                    .insertarFinal(paquete);

            /*
             * Los paquetes entregados ya no pertenecen
             * a la lista doble de pendientes.
             */
            if (estado != EstadoPaquete.ENTREGADO) {
                origen.getPaquetesPendientes()
                        .insertarFinal(paquete);
            }
        }
    }

    /**
     * Reconstruye las colas FIFO conservando exactamente
     * el orden almacenado.
     */
    private static void reconstruirColas(
            String json,
            SistemaLogicTrack sistema) {

        String contenido
                = ConversorJson.obtenerContenidoArreglo(
                        json,
                        "centros"
                );

        List<String> objetos
                = ConversorJson.separarObjetos(contenido);

        for (String objeto : objetos) {
            int idCentro
                    = ConversorJson.obtenerEntero(
                            objeto,
                            "id"
                    );

            CentroDistribucion centro
                    = sistema.buscarCentroPorId(idCentro);

            List<Integer> idsPaquetes
                    = ConversorJson.obtenerArregloEnteros(
                            objeto,
                            "colaDespacho"
                    );

            centro.getColaDespacho().limpiar();

            for (Integer idPaquete : idsPaquetes) {
                Paquete paquete
                        = sistema.buscarPaquetePorId(
                                idPaquete
                        );

                if (paquete != null) {
                    centro.getColaDespacho()
                            .encolar(paquete);
                }
            }
        }
    }

    /**
     * Reconstruye el historial manteniendo el orden LIFO.
     *
     * Como el JSON almacena primero la entrega más reciente,
     * se recorre desde el final hacia el inicio antes de apilar.
     */
    private static void cargarEntregas(
            String json,
            SistemaLogicTrack sistema) {

        String contenido
                = ConversorJson.obtenerContenidoArreglo(
                        json,
                        "entregas"
                );

        List<String> objetos
                = ConversorJson.separarObjetos(contenido);

        for (int indice = objetos.size() - 1;
                indice >= 0;
                indice--) {

            String objeto = objetos.get(indice);

            int idPaquete
                    = ConversorJson.obtenerEntero(
                            objeto,
                            "idPaquete"
                    );

            int idTransportista
                    = ConversorJson.obtenerEntero(
                            objeto,
                            "idTransportista"
                    );

            String fechaTexto
                    = ConversorJson.obtenerTexto(
                            objeto,
                            "fechaHora"
                    );

            String resultadoTexto
                    = ConversorJson.obtenerTexto(
                            objeto,
                            "resultado"
                    );

            Paquete paquete
                    = sistema.buscarPaquetePorId(idPaquete);

            Transportista transportista
                    = sistema.buscarTransportistaPorId(
                            idTransportista
                    );

            if (paquete == null || transportista == null) {
                continue;
            }

            Entrega entrega = new Entrega(
                    paquete,
                    transportista,
                    LocalDateTime.parse(fechaTexto),
                    ResultadoEntrega.valueOf(resultadoTexto)
            );

            sistema.getHistorialEntregas()
                    .apilar(entrega);
        }
    }

    /**
     * Obtiene una propiedad numérica opcional.
     *
     * Se utiliza principalmente para valores que pueden ser null.
     */
    private static String obtenerValorOpcional(
            String objetoJson,
            String propiedad) {

        String clave = "\"" + propiedad + "\"";
        int posicionClave = objetoJson.indexOf(clave);

        if (posicionClave < 0) {
            return null;
        }

        int posicionDosPuntos = objetoJson.indexOf(
                ':',
                posicionClave + clave.length()
        );

        if (posicionDosPuntos < 0) {
            return null;
        }

        int inicio = posicionDosPuntos + 1;

        while (inicio < objetoJson.length()
                && Character.isWhitespace(
                        objetoJson.charAt(inicio)
                )) {

            inicio++;
        }

        int fin = inicio;

        while (fin < objetoJson.length()) {
            char caracter = objetoJson.charAt(fin);

            if (caracter == ','
                    || caracter == '}'
                    || caracter == ']') {

                break;
            }

            fin++;
        }

        return objetoJson.substring(
                inicio,
                fin
        ).trim();
    }
}