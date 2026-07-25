package modelo.estructuras.lista;

import java.util.Objects;
import java.util.function.Predicate;

/**
 * Implementa una lista doblemente enlazada genérica.
 *
 * Cada nodo mantiene referencias hacia el nodo anterior y el siguiente.
 * En LogiTrack se utilizará para administrar los paquetes pendientes
 * de cada centro y permitir navegación bidireccional desde la GUI.
 *
 * @param <T> tipo de dato almacenado en la lista
 * @author Kendall Barboza
 */
public class ListaDoble<T> {

    private NodoDoble<T> primero;
    private NodoDoble<T> ultimo;
    private NodoDoble<T> actual;
    private int tamanio;

    /**
     * Crea una lista doble vacía.
     */
    public ListaDoble() {
        primero = null;
        ultimo = null;
        actual = null;
        tamanio = 0;
    }

    /**
     * Inserta un elemento al final de la lista.
     *
     * @param dato elemento que se desea insertar
     */
    public void insertarFinal(T dato) {
        validarDato(dato);

        NodoDoble<T> nuevoNodo = new NodoDoble<>(dato);

        if (estaVacia()) {
            primero = nuevoNodo;
            ultimo = nuevoNodo;
            actual = nuevoNodo;
        } else {
            nuevoNodo.setAnterior(ultimo);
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

        NodoDoble<T> nuevoNodo = new NodoDoble<>(dato);

        if (estaVacia()) {
            primero = nuevoNodo;
            ultimo = nuevoNodo;
            actual = nuevoNodo;
        } else {
            nuevoNodo.setSiguiente(primero);
            primero.setAnterior(nuevoNodo);
            primero = nuevoNodo;
        }

        tamanio++;
    }

    /**
     * Busca iterativamente un elemento.
     *
     * @param dato elemento que se desea buscar
     * @return elemento encontrado o null
     */
    public T buscar(T dato) {
        if (dato == null) {
            return null;
        }

        NodoDoble<T> nodoEncontrado = buscarNodo(dato);

        if (nodoEncontrado == null) {
            return null;
        }

        return nodoEncontrado.getDato();
    }

    /**
     * Busca recursivamente un elemento mediante equals.
     *
     * @param dato elemento que se desea buscar
     * @return elemento encontrado o null
     */
    public T buscarRecursivo(T dato) {
        if (dato == null) {
            return null;
        }

        NodoDoble<T> nodoEncontrado
                = buscarRecursivo(primero, dato);

        if (nodoEncontrado == null) {
            return null;
        }

        return nodoEncontrado.getDato();
    }

    /**
     * Método recursivo auxiliar.
     *
     * Caso base 1: el nodo es null, por lo tanto el dato no existe.
     * Caso base 2: el dato del nodo coincide con el buscado.
     * Caso recursivo: continúa con el siguiente nodo.
     */
    private NodoDoble<T> buscarRecursivo(
            NodoDoble<T> nodo,
            T dato) {

        if (nodo == null) {
            return null;
        }

        if (Objects.equals(nodo.getDato(), dato)) {
            return nodo;
        }

        return buscarRecursivo(nodo.getSiguiente(), dato);
    }

    /**
     * Retorna un elemento según su índice.
     *
     * @param indice posición comenzando en cero
     * @return elemento almacenado
     */
    public T obtener(int indice) {
        return obtenerNodo(indice).getDato();
    }

    /**
     * Actualiza el elemento de una posición específica.
     *
     * @param indice posición que se desea modificar
     * @param nuevoDato nuevo elemento
     */
    public void actualizar(int indice, T nuevoDato) {
        validarDato(nuevoDato);

        NodoDoble<T> nodo = obtenerNodo(indice);
        nodo.setDato(nuevoDato);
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

        NodoDoble<T> nodoEliminar = buscarNodo(dato);

        if (nodoEliminar == null) {
            return false;
        }

        eliminarNodo(nodoEliminar);
        return true;
    }

    /**
     * Elimina un elemento según su índice.
     *
     * @param indice posición del elemento
     * @return elemento eliminado
     */
    public T eliminarEn(int indice) {
        NodoDoble<T> nodoEliminar = obtenerNodo(indice);
        T datoEliminado = nodoEliminar.getDato();

        eliminarNodo(nodoEliminar);

        return datoEliminado;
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
        eliminarNodo(primero);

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

        T datoEliminado = ultimo.getDato();
        eliminarNodo(ultimo);

        return datoEliminado;
    }

    /**
     * Posiciona el navegador en el primer elemento.
     *
     * @return primer elemento o null si la lista está vacía
     */
    public T irAlPrimero() {
        actual = primero;
        return obtenerActual();
    }

    /**
     * Posiciona el navegador en el último elemento.
     *
     * @return último elemento o null si la lista está vacía
     */
    public T irAlUltimo() {
        actual = ultimo;
        return obtenerActual();
    }

    /**
     * Avanza hacia el siguiente nodo.
     *
     * @return siguiente elemento o el actual si ya está en el último
     */
    public T siguiente() {
        if (actual == null) {
            return null;
        }

        if (actual.getSiguiente() != null) {
            actual = actual.getSiguiente();
        }

        return actual.getDato();
    }

    /**
     * Retrocede hacia el nodo anterior.
     *
     * @return elemento anterior o el actual si ya está en el primero
     */
    public T anterior() {
        if (actual == null) {
            return null;
        }

        if (actual.getAnterior() != null) {
            actual = actual.getAnterior();
        }

        return actual.getDato();
    }

    /**
     * Retorna el elemento donde se encuentra el navegador.
     *
     * @return dato actual o null
     */
    public T obtenerActual() {
        if (actual == null) {
            return null;
        }

        return actual.getDato();
    }

    /**
     * Determina si existe un siguiente elemento.
     *
     * @return true si puede avanzarse
     */
    public boolean tieneSiguiente() {
        return actual != null && actual.getSiguiente() != null;
    }

    /**
     * Determina si existe un elemento anterior.
     *
     * @return true si puede retrocederse
     */
    public boolean tieneAnterior() {
        return actual != null && actual.getAnterior() != null;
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
     * Indica si la lista está vacía.
     *
     * @return true si no contiene elementos
     */
    public boolean estaVacia() {
        return primero == null;
    }

    /**
     * Retorna el número de elementos.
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
        NodoDoble<T> nodo = primero;

        while (nodo != null) {
            NodoDoble<T> siguienteNodo = nodo.getSiguiente();

            nodo.setAnterior(null);
            nodo.setSiguiente(null);

            nodo = siguienteNodo;
        }

        primero = null;
        ultimo = null;
        actual = null;
        tamanio = 0;
    }

    /**
     * Retorna los elementos desde el primero hasta el último.
     *
     * @return representación textual
     */
    @Override
    public String toString() {
        if (estaVacia()) {
            return "Lista vacía";
        }

        StringBuilder resultado = new StringBuilder();
        NodoDoble<T> nodo = primero;

        while (nodo != null) {
            resultado.append(nodo.getDato());

            if (nodo.getSiguiente() != null) {
                resultado.append(System.lineSeparator());
            }

            nodo = nodo.getSiguiente();
        }

        return resultado.toString();
    }

    /**
     * Retorna los elementos desde el último hasta el primero.
     *
     * @return representación inversa
     */
    public String toStringInverso() {
        if (estaVacia()) {
            return "Lista vacía";
        }

        StringBuilder resultado = new StringBuilder();
        NodoDoble<T> nodo = ultimo;

        while (nodo != null) {
            resultado.append(nodo.getDato());

            if (nodo.getAnterior() != null) {
                resultado.append(System.lineSeparator());
            }

            nodo = nodo.getAnterior();
        }

        return resultado.toString();
    }

    private NodoDoble<T> buscarNodo(T dato) {
        NodoDoble<T> nodo = primero;

        while (nodo != null) {
            if (Objects.equals(nodo.getDato(), dato)) {
                return nodo;
            }

            nodo = nodo.getSiguiente();
        }

        return null;
    }

    private NodoDoble<T> obtenerNodo(int indice) {
        validarIndice(indice);

        /*
         * Se selecciona el extremo más cercano para reducir
         * la cantidad de desplazamientos.
         */
        if (indice < tamanio / 2) {
            NodoDoble<T> nodo = primero;

            for (int posicion = 0;
                    posicion < indice;
                    posicion++) {

                nodo = nodo.getSiguiente();
            }

            return nodo;
        }

        NodoDoble<T> nodo = ultimo;

        for (int posicion = tamanio - 1;
                posicion > indice;
                posicion--) {

            nodo = nodo.getAnterior();
        }

        return nodo;
    }

    private void eliminarNodo(NodoDoble<T> nodoEliminar) {
        NodoDoble<T> anteriorNodo = nodoEliminar.getAnterior();
        NodoDoble<T> siguienteNodo = nodoEliminar.getSiguiente();

        if (anteriorNodo == null) {
            primero = siguienteNodo;
        } else {
            anteriorNodo.setSiguiente(siguienteNodo);
        }

        if (siguienteNodo == null) {
            ultimo = anteriorNodo;
        } else {
            siguienteNodo.setAnterior(anteriorNodo);
        }

        if (actual == nodoEliminar) {
            /*
             * Si se elimina el nodo actual, el navegador se mueve
             * preferiblemente al siguiente. Si no existe, al anterior.
             */
            actual = siguienteNodo != null
                    ? siguienteNodo
                    : anteriorNodo;
        }

        nodoEliminar.setAnterior(null);
        nodoEliminar.setSiguiente(null);

        tamanio--;

        if (tamanio == 0) {
            primero = null;
            ultimo = null;
            actual = null;
        }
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
    
    /**
 * Busca recursivamente un elemento que cumpla una condición.
 *
 * @param condicion condición que debe cumplir el elemento
 * @return elemento encontrado o null
 */
public T buscarRecursivo(Predicate<T> condicion) {
    if (condicion == null) {
        throw new IllegalArgumentException(
                "La condición de búsqueda es obligatoria."
        );
    }

    return buscarRecursivoPorCondicion(
            primero,
            condicion
    );
}

/**
 * Método auxiliar recursivo.
 *
 * Caso base 1: el nodo es null, el elemento no existe.
 * Caso base 2: el dato cumple la condición.
 * Caso recursivo: continuar con el nodo siguiente.
 */
private T buscarRecursivoPorCondicion(
        NodoDoble<T> nodo,
        Predicate<T> condicion) {

    if (nodo == null) {
        return null;
    }

    if (condicion.test(nodo.getDato())) {
        return nodo.getDato();
    }

    return buscarRecursivoPorCondicion(
            nodo.getSiguiente(),
            condicion
    );
}

}