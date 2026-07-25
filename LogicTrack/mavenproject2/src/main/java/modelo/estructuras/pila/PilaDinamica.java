package modelo.estructuras.pila;

import modelo.estructuras.lista.NodoSimple;

/**
 * Implementa una pila dinámica genérica bajo el principio LIFO.
 *
 * El último elemento en entrar es el primero en salir.
 *
 * @param <T> tipo de dato almacenado
 * @author Kendall Barboza
 */
public class PilaDinamica<T> {

    private NodoSimple<T> cima;
    private int tamanio;

    /**
     * Crea una pila vacía.
     */
    public PilaDinamica() {
        cima = null;
        tamanio = 0;
    }

    /**
     * Inserta un elemento en la cima.
     *
     * @param dato elemento que se desea apilar
     */
    public void apilar(T dato) {
        validarDato(dato);

        NodoSimple<T> nuevoNodo = new NodoSimple<>(dato);

        nuevoNodo.setSiguiente(cima);
        cima = nuevoNodo;
        tamanio++;
    }

    /**
     * Elimina y retorna el elemento ubicado en la cima.
     *
     * @return elemento desapilado
     */
    public T desapilar() {
        if (estaVacia()) {
            throw new IllegalStateException(
                    "No se puede desapilar porque la pila está vacía."
            );
        }

        NodoSimple<T> nodoEliminado = cima;
        T dato = nodoEliminado.getDato();

        cima = cima.getSiguiente();
        nodoEliminado.setSiguiente(null);
        tamanio--;

        return dato;
    }

    /**
     * Retorna el elemento de la cima sin eliminarlo.
     *
     * @return elemento ubicado en la cima
     */
    public T verCima() {
        if (estaVacia()) {
            throw new IllegalStateException(
                    "La pila está vacía."
            );
        }

        return cima.getDato();
    }

    /**
     * Obtiene un elemento sin modificar la pila.
     *
     * La posición cero corresponde a la cima, es decir,
     * al elemento más reciente.
     *
     * @param indice posición del elemento
     * @return elemento almacenado
     */
    public T obtener(int indice) {
        validarIndice(indice);

        NodoSimple<T> nodo = cima;

        for (int posicion = 0;
                posicion < indice;
                posicion++) {

            nodo = nodo.getSiguiente();
        }

        return nodo.getDato();
    }

    /**
     * Indica si la pila está vacía.
     *
     * @return true si no contiene elementos
     */
    public boolean estaVacia() {
        return cima == null;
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
     * Elimina todos los elementos.
     */
    public void limpiar() {
        NodoSimple<T> nodo = cima;

        while (nodo != null) {
            NodoSimple<T> siguiente = nodo.getSiguiente();
            nodo.setSiguiente(null);
            nodo = siguiente;
        }

        cima = null;
        tamanio = 0;
    }

    /**
     * Retorna el contenido desde el elemento más reciente
     * hasta el más antiguo sin modificar la pila.
     *
     * @return representación textual
     */
    @Override
    public String toString() {
        if (estaVacia()) {
            return "Pila vacía";
        }

        StringBuilder resultado = new StringBuilder();
        NodoSimple<T> nodo = cima;

        while (nodo != null) {
            resultado.append(nodo.getDato());

            if (nodo.getSiguiente() != null) {
                resultado.append(System.lineSeparator());
            }

            nodo = nodo.getSiguiente();
        }

        return resultado.toString();
    }

    private void validarDato(T dato) {
        if (dato == null) {
            throw new IllegalArgumentException(
                    "No se puede apilar un dato nulo."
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