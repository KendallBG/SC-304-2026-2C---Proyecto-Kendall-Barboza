package modelo.estructuras.lista;

/**
 * Representa un nodo genérico con una única referencia
 * hacia el siguiente nodo.
 *
 * Este nodo será utilizado por estructuras lineales como
 * la lista enlazada simple, la cola dinámica y la pila dinámica.
 *
 * @param <T> tipo de dato almacenado en el nodo
 * @author Kendall Barboza
 */
public class NodoSimple<T> {

    private T dato;
    private NodoSimple<T> siguiente;

    /**
     * Crea un nodo con el dato recibido.
     *
     * Al momento de crearse, el nodo no tiene un siguiente.
     *
     * @param dato información que almacenará el nodo
     */
    public NodoSimple(T dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    public T getDato() {
        return dato;
    }

    public void setDato(T dato) {
        this.dato = dato;
    }

    public NodoSimple<T> getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoSimple<T> siguiente) {
        this.siguiente = siguiente;
    }
}