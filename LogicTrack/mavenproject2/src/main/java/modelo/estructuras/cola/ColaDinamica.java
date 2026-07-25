package modelo.estructuras.cola;

import modelo.estructuras.lista.NodoSimple;

/**
 * Implementa una cola dinámica genérica bajo el principio FIFO.
 *
 * El primer elemento en entrar es el primero en salir.
 *
 * @param <T> tipo de dato almacenado
 * @author Kendall Barboza
 */
public class ColaDinamica<T> {

    private NodoSimple<T> frente;
    private NodoSimple<T> finalCola;
    private int tamanio;

    /**
     * Crea una cola vacía.
     */
    public ColaDinamica() {
        frente = null;
        finalCola = null;
        tamanio = 0;
    }

    /**
     * Inserta un elemento al final de la cola.
     *
     * @param dato elemento que se desea encolar
     */
    public void encolar(T dato) {
        validarDato(dato);

        NodoSimple<T> nuevoNodo = new NodoSimple<>(dato);

        if (estaVacia()) {
            frente = nuevoNodo;
            finalCola = nuevoNodo;
        } else {
            finalCola.setSiguiente(nuevoNodo);
            finalCola = nuevoNodo;
        }

        tamanio++;
    }

    /**
     * Elimina y retorna el elemento ubicado al frente.
     *
     * @return elemento desencolado
     */
    public T desencolar() {
        if (estaVacia()) {
            throw new IllegalStateException(
                    "No se puede desencolar porque la cola está vacía."
            );
        }

        NodoSimple<T> nodoEliminado = frente;
        T dato = nodoEliminado.getDato();

        frente = frente.getSiguiente();
        nodoEliminado.setSiguiente(null);
        tamanio--;

        if (frente == null) {
            finalCola = null;
        }

        return dato;
    }

    /**
     * Retorna el elemento ubicado al frente sin eliminarlo.
     *
     * @return elemento del frente
     */
    public T verFrente() {
        if (estaVacia()) {
            throw new IllegalStateException(
                    "La cola está vacía."
            );
        }

        return frente.getDato();
    }

    /**
     * Obtiene un elemento por posición sin modificar la cola.
     *
     * La posición cero corresponde al frente de la cola.
     *
     * @param indice posición del elemento
     * @return elemento almacenado
     */
    public T obtener(int indice) {
        validarIndice(indice);

        NodoSimple<T> nodo = frente;

        for (int posicion = 0;
                posicion < indice;
                posicion++) {

            nodo = nodo.getSiguiente();
        }

        return nodo.getDato();
    }

    /**
     * Indica si la cola está vacía.
     *
     * @return true si no contiene elementos
     */
    public boolean estaVacia() {
        return frente == null;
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
        NodoSimple<T> nodo = frente;

        while (nodo != null) {
            NodoSimple<T> siguiente = nodo.getSiguiente();
            nodo.setSiguiente(null);
            nodo = siguiente;
        }

        frente = null;
        finalCola = null;
        tamanio = 0;
    }

    /**
     * Retorna el contenido en orden FIFO sin modificar la cola.
     *
     * @return representación textual
     */
    @Override
    public String toString() {
        if (estaVacia()) {
            return "Cola vacía";
        }

        StringBuilder resultado = new StringBuilder();
        NodoSimple<T> nodo = frente;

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
                    "No se puede encolar un dato nulo."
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