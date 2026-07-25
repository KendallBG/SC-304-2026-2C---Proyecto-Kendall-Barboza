package modelo.estructuras.lista;

import java.util.Objects;

/**
 * Implementa una lista enlazada simple genérica.
 *
 * Cada nodo mantiene una referencia únicamente hacia el siguiente nodo.
 * En LogiTrack se utilizará principalmente para gestionar el catálogo
 * global de centros de distribución.
 *
 * @param <T> tipo de dato almacenado en la lista
 * @author Kendall Barboza
 */
public class ListaSimple<T> {

    private NodoSimple<T> primero;
    private NodoSimple<T> ultimo;
    private int tamanio;

    /**
     * Crea una lista enlazada simple vacía.
     */
    public ListaSimple() {
        primero = null;
        ultimo = null;
        tamanio = 0;
    }

    /**
     * Inserta un elemento al final de la lista.
     *
     * @param dato elemento que se desea insertar
     */
    public void insertarFinal(T dato) {
        validarDato(dato);

        NodoSimple<T> nuevoNodo = new NodoSimple<>(dato);

        if (estaVacia()) {
            primero = nuevoNodo;
            ultimo = nuevoNodo;
        } else {
            ultimo.setSiguiente(nuevoNodo);
            ultimo = nuevoNodo;
        }

        tamanio++;
    }

    /**
     * Inserta un elemento al inicio de la lista.
     *
     * @param dato elemento que se desea insertar
     */
    public void insertarInicio(T dato) {
        validarDato(dato);

        NodoSimple<T> nuevoNodo = new NodoSimple<>(dato);
        nuevoNodo.setSiguiente(primero);
        primero = nuevoNodo;

        if (ultimo == null) {
            ultimo = nuevoNodo;
        }

        tamanio++;
    }

    /**
     * Busca un elemento mediante su método equals.
     *
     * @param dato elemento que se desea buscar
     * @return elemento encontrado o null si no existe
     */
    public T buscar(T dato) {
        if (dato == null) {
            return null;
        }

        NodoSimple<T> actual = primero;

        while (actual != null) {
            if (Objects.equals(actual.getDato(), dato)) {
                return actual.getDato();
            }

            actual = actual.getSiguiente();
        }

        return null;
    }

    /**
     * Indica si la lista contiene el elemento recibido.
     *
     * @param dato elemento que se desea verificar
     * @return true si el elemento existe
     */
    public boolean contiene(T dato) {
        return buscar(dato) != null;
    }

    /**
     * Retorna el elemento ubicado en la posición indicada.
     *
     * @param indice posición del elemento, comenzando en cero
     * @return elemento almacenado en la posición
     */
    public T obtener(int indice) {
        validarIndice(indice);

        NodoSimple<T> actual = primero;

        for (int posicion = 0; posicion < indice; posicion++) {
            actual = actual.getSiguiente();
        }

        return actual.getDato();
    }

    /**
     * Reemplaza el dato almacenado en una posición específica.
     *
     * @param indice posición que se desea actualizar
     * @param nuevoDato nuevo elemento
     */
    public void actualizar(int indice, T nuevoDato) {
        validarIndice(indice);
        validarDato(nuevoDato);

        NodoSimple<T> actual = primero;

        for (int posicion = 0; posicion < indice; posicion++) {
            actual = actual.getSiguiente();
        }

        actual.setDato(nuevoDato);
    }

    /**
     * Elimina la primera aparición del elemento recibido.
     *
     * @param dato elemento que se desea eliminar
     * @return true si el elemento fue eliminado
     */
    public boolean eliminar(T dato) {
        if (estaVacia() || dato == null) {
            return false;
        }

        if (Objects.equals(primero.getDato(), dato)) {
            eliminarPrimero();
            return true;
        }

        NodoSimple<T> anterior = primero;
        NodoSimple<T> actual = primero.getSiguiente();

        while (actual != null) {
            if (Objects.equals(actual.getDato(), dato)) {
                anterior.setSiguiente(actual.getSiguiente());

                if (actual == ultimo) {
                    ultimo = anterior;
                }

                actual.setSiguiente(null);
                tamanio--;
                return true;
            }

            anterior = actual;
            actual = actual.getSiguiente();
        }

        return false;
    }

    /**
     * Elimina y retorna el primer elemento.
     *
     * @return elemento eliminado
     */
    public T eliminarPrimero() {
        if (estaVacia()) {
            throw new IllegalStateException(
                    "No se puede eliminar porque la lista está vacía."
            );
        }

        T datoEliminado = primero.getDato();
        NodoSimple<T> nodoEliminado = primero;

        primero = primero.getSiguiente();
        nodoEliminado.setSiguiente(null);
        tamanio--;

        if (primero == null) {
            ultimo = null;
        }

        return datoEliminado;
    }

    /**
     * Elimina y retorna el último elemento.
     *
     * @return elemento eliminado
     */
    public T eliminarUltimo() {
        if (estaVacia()) {
            throw new IllegalStateException(
                    "No se puede eliminar porque la lista está vacía."
            );
        }

        if (tamanio == 1) {
            return eliminarPrimero();
        }

        NodoSimple<T> anterior = primero;

        while (anterior.getSiguiente() != ultimo) {
            anterior = anterior.getSiguiente();
        }

        T datoEliminado = ultimo.getDato();
        ultimo = anterior;
        ultimo.setSiguiente(null);
        tamanio--;

        return datoEliminado;
    }

    /**
     * Retorna el primer elemento sin eliminarlo.
     *
     * @return primer elemento
     */
    public T obtenerPrimero() {
        if (estaVacia()) {
            throw new IllegalStateException(
                    "La lista está vacía."
            );
        }

        return primero.getDato();
    }

    /**
     * Retorna el último elemento sin eliminarlo.
     *
     * @return último elemento
     */
    public T obtenerUltimo() {
        if (estaVacia()) {
            throw new IllegalStateException(
                    "La lista está vacía."
            );
        }

        return ultimo.getDato();
    }

    /**
     * Indica si la lista no contiene elementos.
     *
     * @return true si la lista está vacía
     */
    public boolean estaVacia() {
        return primero == null;
    }

    /**
     * Retorna la cantidad de elementos.
     *
     * @return tamaño actual
     */
    public int getTamanio() {
        return tamanio;
    }

    /**
     * Elimina todos los elementos de la lista.
     */
    public void limpiar() {
        NodoSimple<T> actual = primero;

        while (actual != null) {
            NodoSimple<T> siguiente = actual.getSiguiente();
            actual.setSiguiente(null);
            actual = siguiente;
        }

        primero = null;
        ultimo = null;
        tamanio = 0;
    }

    /**
     * Retorna los elementos en orden de inicio a final.
     *
     * @return representación textual de la lista
     */
    @Override
    public String toString() {
        if (estaVacia()) {
            return "Lista vacía";
        }

        StringBuilder resultado = new StringBuilder();
        NodoSimple<T> actual = primero;

        while (actual != null) {
            resultado.append(actual.getDato());

            if (actual.getSiguiente() != null) {
                resultado.append(System.lineSeparator());
            }

            actual = actual.getSiguiente();
        }

        return resultado.toString();
    }

    private void validarDato(T dato) {
        if (dato == null) {
            throw new IllegalArgumentException(
                    "No se puede insertar un dato nulo."
            );
        }
    }

    private void validarIndice(int indice) {
        if (indice < 0 || indice >= tamanio) {
            throw new IndexOutOfBoundsException(
                    "Índice fuera de rango: " + indice
            );
        }
    }
}