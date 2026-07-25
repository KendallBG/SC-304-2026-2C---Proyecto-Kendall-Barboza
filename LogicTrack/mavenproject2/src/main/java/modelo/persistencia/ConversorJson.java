package modelo.persistencia;

import java.util.ArrayList;
import java.util.List;

/**
 * Proporciona operaciones auxiliares para construir y leer
 * contenido JSON manualmente.
 *
 * No utiliza Gson, Jackson ni librerías externas.
 *
 * Esta clase está adaptada al formato JSON utilizado por LogiTrack.
 *
 * @author Kendall Barboza
 */
public final class ConversorJson {

    private ConversorJson() {
    }

    /**
     * Escapa caracteres especiales para almacenarlos dentro
     * de una cadena JSON.
     *
     * @param texto texto original
     * @return texto escapado
     */
    public static String escapar(String texto) {
        if (texto == null) {
            return "";
        }

        return texto
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }

    /**
     * Restaura una cadena que fue escapada para JSON.
     *
     * @param texto texto almacenado
     * @return texto restaurado
     */
    public static String desescapar(String texto) {
        if (texto == null) {
            return null;
        }

        StringBuilder resultado = new StringBuilder();
        boolean caracterEscapado = false;

        for (int indice = 0; indice < texto.length(); indice++) {
            char caracter = texto.charAt(indice);

            if (caracterEscapado) {
                switch (caracter) {
                    case 'n':
                        resultado.append('\n');
                        break;

                    case 'r':
                        resultado.append('\r');
                        break;

                    case 't':
                        resultado.append('\t');
                        break;

                    case '"':
                        resultado.append('"');
                        break;

                    case '\\':
                        resultado.append('\\');
                        break;

                    default:
                        resultado.append(caracter);
                        break;
                }

                caracterEscapado = false;

            } else if (caracter == '\\') {
                caracterEscapado = true;

            } else {
                resultado.append(caracter);
            }
        }

        if (caracterEscapado) {
            resultado.append('\\');
        }

        return resultado.toString();
    }

    /**
     * Crea una propiedad JSON de tipo String.
     *
     * @param nombre nombre de la propiedad
     * @param valor valor de la propiedad
     * @return propiedad JSON
     */
    public static String propiedadTexto(
            String nombre,
            String valor) {

        if (valor == null) {
            return "\"" + escapar(nombre) + "\": null";
        }

        return "\""
                + escapar(nombre)
                + "\": \""
                + escapar(valor)
                + "\"";
    }

    /**
     * Crea una propiedad JSON de tipo numérico.
     *
     * @param nombre nombre de la propiedad
     * @param valor valor numérico
     * @return propiedad JSON
     */
    public static String propiedadNumero(
            String nombre,
            Number valor) {

        if (valor == null) {
            return "\"" + escapar(nombre) + "\": null";
        }

        return "\""
                + escapar(nombre)
                + "\": "
                + valor;
    }

    /**
     * Obtiene un String desde un objeto JSON.
     *
     * @param objetoJson objeto JSON
     * @param propiedad propiedad buscada
     * @return valor encontrado o null
     */
    public static String obtenerTexto(
            String objetoJson,
            String propiedad) {

        String valorCrudo = obtenerValorCrudo(
                objetoJson,
                propiedad
        );

        if (valorCrudo == null
                || valorCrudo.equals("null")) {

            return null;
        }

        valorCrudo = valorCrudo.trim();

        if (valorCrudo.length() >= 2
                && valorCrudo.startsWith("\"")
                && valorCrudo.endsWith("\"")) {

            valorCrudo = valorCrudo.substring(
                    1,
                    valorCrudo.length() - 1
            );
        }

        return desescapar(valorCrudo);
    }

    /**
     * Obtiene un entero desde un objeto JSON.
     *
     * @param objetoJson objeto JSON
     * @param propiedad propiedad buscada
     * @return valor entero
     */
    public static int obtenerEntero(
            String objetoJson,
            String propiedad) {

        String valor = obtenerValorCrudo(
                objetoJson,
                propiedad
        );

        if (valor == null || valor.equals("null")) {
            throw new IllegalArgumentException(
                    "No se encontró la propiedad numérica: "
                    + propiedad
            );
        }

        return Integer.parseInt(valor.trim());
    }

    /**
     * Obtiene un double desde un objeto JSON.
     *
     * @param objetoJson objeto JSON
     * @param propiedad propiedad buscada
     * @return valor decimal
     */
    public static double obtenerDecimal(
            String objetoJson,
            String propiedad) {

        String valor = obtenerValorCrudo(
                objetoJson,
                propiedad
        );

        if (valor == null || valor.equals("null")) {
            throw new IllegalArgumentException(
                    "No se encontró la propiedad decimal: "
                    + propiedad
            );
        }

        return Double.parseDouble(valor.trim());
    }

    /**
     * Extrae el contenido de un arreglo asociado a una propiedad.
     *
     * Ejemplo:
     *
     * "centros": [{...}, {...}]
     *
     * Retorna:
     *
     * {...}, {...}
     *
     * @param json JSON completo
     * @param propiedad propiedad que contiene el arreglo
     * @return contenido interno del arreglo
     */
    public static String obtenerContenidoArreglo(
            String json,
            String propiedad) {

        String clave = "\"" + propiedad + "\"";
        int posicionClave = json.indexOf(clave);

        if (posicionClave < 0) {
            return "";
        }

        int inicioArreglo = json.indexOf(
                '[',
                posicionClave + clave.length()
        );

        if (inicioArreglo < 0) {
            return "";
        }

        int finArreglo = buscarCierre(
                json,
                inicioArreglo,
                '[',
                ']'
        );

        if (finArreglo < 0) {
            throw new IllegalArgumentException(
                    "El arreglo JSON de la propiedad "
                    + propiedad
                    + " no está correctamente cerrado."
            );
        }

        return json.substring(
                inicioArreglo + 1,
                finArreglo
        );
    }

    /**
     * Separa los objetos contenidos en un arreglo JSON.
     *
     * @param contenidoArreglo contenido interno del arreglo
     * @return lista de objetos JSON
     */
    public static List<String> separarObjetos(
            String contenidoArreglo) {

        List<String> objetos = new ArrayList<>();

        if (contenidoArreglo == null
                || contenidoArreglo.isBlank()) {

            return objetos;
        }

        boolean dentroCadena = false;
        boolean escapado = false;
        int nivelLlaves = 0;
        int inicioObjeto = -1;

        for (int indice = 0;
                indice < contenidoArreglo.length();
                indice++) {

            char caracter = contenidoArreglo.charAt(indice);

            if (dentroCadena) {
                if (escapado) {
                    escapado = false;

                } else if (caracter == '\\') {
                    escapado = true;

                } else if (caracter == '"') {
                    dentroCadena = false;
                }

                continue;
            }

            if (caracter == '"') {
                dentroCadena = true;
                continue;
            }

            if (caracter == '{') {
                if (nivelLlaves == 0) {
                    inicioObjeto = indice;
                }

                nivelLlaves++;

            } else if (caracter == '}') {
                nivelLlaves--;

                if (nivelLlaves == 0
                        && inicioObjeto >= 0) {

                    objetos.add(
                            contenidoArreglo.substring(
                                    inicioObjeto,
                                    indice + 1
                            )
                    );

                    inicioObjeto = -1;
                }
            }
        }

        return objetos;
    }

    /**
     * Extrae un arreglo de enteros desde una propiedad JSON.
     *
     * Ejemplo:
     *
     * "idsPaquetes": [1, 2, 3]
     *
     * @param objetoJson objeto JSON
     * @param propiedad nombre de la propiedad
     * @return lista de enteros
     */
    public static List<Integer> obtenerArregloEnteros(
            String objetoJson,
            String propiedad) {

        List<Integer> numeros = new ArrayList<>();

        String contenido = obtenerContenidoArreglo(
                objetoJson,
                propiedad
        );

        if (contenido.isBlank()) {
            return numeros;
        }

        String[] partes = contenido.split(",");

        for (String parte : partes) {
            String valor = parte.trim();

            if (!valor.isEmpty()) {
                numeros.add(
                        Integer.parseInt(valor)
                );
            }
        }

        return numeros;
    }

    /**
     * Busca el valor crudo de una propiedad JSON.
     *
     * Puede retornar texto entre comillas, números, null,
     * objetos o arreglos.
     */
    private static String obtenerValorCrudo(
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

        int inicioValor = posicionDosPuntos + 1;

        while (inicioValor < objetoJson.length()
                && Character.isWhitespace(
                        objetoJson.charAt(inicioValor)
                )) {

            inicioValor++;
        }

        if (inicioValor >= objetoJson.length()) {
            return null;
        }

        char primerCaracter
                = objetoJson.charAt(inicioValor);

        if (primerCaracter == '"') {
            return leerCadenaJson(
                    objetoJson,
                    inicioValor
            );
        }

        if (primerCaracter == '[') {
            int cierre = buscarCierre(
                    objetoJson,
                    inicioValor,
                    '[',
                    ']'
            );

            return objetoJson.substring(
                    inicioValor,
                    cierre + 1
            );
        }

        if (primerCaracter == '{') {
            int cierre = buscarCierre(
                    objetoJson,
                    inicioValor,
                    '{',
                    '}'
            );

            return objetoJson.substring(
                    inicioValor,
                    cierre + 1
            );
        }

        int finValor = inicioValor;

        while (finValor < objetoJson.length()) {
            char caracter = objetoJson.charAt(finValor);

            if (caracter == ','
                    || caracter == '}'
                    || caracter == ']') {

                break;
            }

            finValor++;
        }

        return objetoJson.substring(
                inicioValor,
                finValor
        ).trim();
    }

    /**
     * Lee una cadena JSON completa, respetando caracteres escapados.
     */
    private static String leerCadenaJson(
            String json,
            int inicioComilla) {

        boolean escapado = false;

        for (int indice = inicioComilla + 1;
                indice < json.length();
                indice++) {

            char caracter = json.charAt(indice);

            if (escapado) {
                escapado = false;

            } else if (caracter == '\\') {
                escapado = true;

            } else if (caracter == '"') {
                return json.substring(
                        inicioComilla,
                        indice + 1
                );
            }
        }

        throw new IllegalArgumentException(
                "La cadena JSON no está correctamente cerrada."
        );
    }

    /**
     * Busca el cierre correspondiente de un arreglo u objeto,
     * respetando cadenas de texto y estructuras anidadas.
     */
    private static int buscarCierre(
            String texto,
            int posicionInicio,
            char simboloApertura,
            char simboloCierre) {

        int nivel = 0;
        boolean dentroCadena = false;
        boolean escapado = false;

        for (int indice = posicionInicio;
                indice < texto.length();
                indice++) {

            char caracter = texto.charAt(indice);

            if (dentroCadena) {
                if (escapado) {
                    escapado = false;

                } else if (caracter == '\\') {
                    escapado = true;

                } else if (caracter == '"') {
                    dentroCadena = false;
                }

                continue;
            }

            if (caracter == '"') {
                dentroCadena = true;
                continue;
            }

            if (caracter == simboloApertura) {
                nivel++;

            } else if (caracter == simboloCierre) {
                nivel--;

                if (nivel == 0) {
                    return indice;
                }
            }
        }

        return -1;
    }
}