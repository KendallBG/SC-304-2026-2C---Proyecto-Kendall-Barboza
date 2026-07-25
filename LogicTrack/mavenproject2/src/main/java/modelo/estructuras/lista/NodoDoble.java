package modelo.estructuras.lista;

/**
 * Representa un nodo genérico con referencias al nodo
 * anterior y al nodo siguiente.
 *
 * Este nodo será utilizado por la lista doblemente enlazada
 * que almacenará los paquetes de cada centro de distribución.
 *
 * @param <T> tipo de dato almacenado en el nodo
 * @author Kendall Barboza
 */
public class NodoDoble<T> {

    private T dato;
    private NodoDoble<T> anterior;
    private NodoDoble<T> siguiente;

    /**
     * Crea un nodo doble con el dato recibido.
     *
     * Al momento de crearse, el nodo no tiene conexiones.
     *
     * @param dato información que almacenará el nodo
     */
    public NodoDoble(T dato) {
        this.dato = dato;
        this.anterior = null;
        this.siguiente = null;
    }

    public T getDato() {
        return dato;
    }

    public void setDato(T dato) {
        this.dato = dato;
    }

    public NodoDoble<T> getAnterior() {
        return anterior;
    }

    public void setAnterior(NodoDoble<T> anterior) {
        this.anterior = anterior;
    }

    public NodoDoble<T> getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoDoble<T> siguiente) {
        this.siguiente = siguiente;
    }
}