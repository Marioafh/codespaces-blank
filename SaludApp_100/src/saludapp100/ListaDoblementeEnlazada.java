package saludapp100;

// Lista doblemente enlazada para el historial de registros de salud
// Con esta estructura podemos ir hacia adelante Y hacia atras en el historial
// Eso es lo que la hace mejor que la lista simple para este caso
public class ListaDoblementeEnlazada {

    private Nodo cabeza;    // primer nodo de la lista
    private Nodo cola;      // ultimo nodo de la lista
    private Nodo actual;    // nodo en el que estamos parados ahora
    private int tamano;

    public ListaDoblementeEnlazada() {
        cabeza = null;
        cola = null;
        actual = null;
        tamano = 0;
    }

    // Agrega un nuevo registro al final de la lista
    public void agregar(RegistroSalud registro) {
        Nodo nuevo = new Nodo(registro);

        if (cabeza == null) {
            // Lista vacia: el nuevo nodo es cabeza y cola al mismo tiempo
            cabeza = nuevo;
            cola = nuevo;
        } else {
            // Conectar el nuevo nodo al final
            nuevo.anterior = cola;   // el nuevo apunta al que era cola
            cola.siguiente = nuevo;  // el que era cola apunta al nuevo
            cola = nuevo;            // actualizamos quien es la cola
        }

        actual = nuevo;  // el registro recien agregado queda como el actual
        tamano++;
    }

    // Mueve el puntero actual al siguiente nodo y regresa su dato
    public RegistroSalud moverSiguiente() {
        if (actual != null && actual.siguiente != null) {
            actual = actual.siguiente;
        }
        return actual != null ? actual.dato : null;
    }

    // Mueve el puntero actual al nodo anterior y regresa su dato
    public RegistroSalud moverAnterior() {
        if (actual != null && actual.anterior != null) {
            actual = actual.anterior;
        }
        return actual != null ? actual.dato : null;
    }

    // Regresa el dato del nodo actual sin mover el puntero
    public RegistroSalud getActual() {
        return actual != null ? actual.dato : null;
    }

    // Va al primer registro (cabeza)
    public RegistroSalud irAlPrimero() {
        actual = cabeza;
        return cabeza != null ? cabeza.dato : null;
    }

    // Va al ultimo registro (cola)
    public RegistroSalud irAlUltimo() {
        actual = cola;
        return cola != null ? cola.dato : null;
    }

    // Verifica si el nodo actual tiene un anterior
    public boolean tieneAnterior() {
        return actual != null && actual.anterior != null;
    }

    // Verifica si el nodo actual tiene un siguiente
    public boolean tieneSiguiente() {
        return actual != null && actual.siguiente != null;
    }

    public int getTamano() {
        return tamano;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    // Calcula en que posicion (1, 2, 3...) estamos parados
    public int getPosicionActual() {
        if (actual == null) {
            return 0;
        }
        Nodo temp = cabeza;
        int posicion = 1;
        while (temp != null && temp != actual) {
            temp = temp.siguiente;
            posicion++;
        }
        return posicion;
    }

    // Regresa todos los registros como arreglo de Strings para mostrar en la lista
    public String[] toStringArray() {
        String[] resultado = new String[tamano];
        Nodo temp = cabeza;
        int i = 0;
        while (temp != null) {
            resultado[i] = temp.dato.toString();
            temp = temp.siguiente;
            i++;
        }
        return resultado;
    }
}
