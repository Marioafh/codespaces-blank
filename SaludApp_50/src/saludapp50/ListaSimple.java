package saludapp50;

// Lista simplemente enlazada para guardar los registros de salud
// Solo vamos a poder ir hacia adelante, no hacia atras :(
public class ListaSimple {

    private NodoSalud cabeza;
    private int tamano;

    public ListaSimple() {
        cabeza = null;
        tamano = 0;
    }

    // Agrega un registro al final de la lista
    public void agregar(RegistroSalud registro) {
        NodoSalud nuevo = new NodoSalud(registro);

        if (cabeza == null) {
            // Si la lista esta vacia, el nuevo nodo es la cabeza
            cabeza = nuevo;
        } else {
            // Si no, recorremos hasta el final
            NodoSalud actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        tamano++;
    }

    // Regresa el ultimo registro guardado
    public RegistroSalud obtenerUltimo() {
        if (cabeza == null) {
            return null;
        }
        NodoSalud actual = cabeza;
        while (actual.siguiente != null) {
            actual = actual.siguiente;
        }
        return actual.dato;
    }

    public int getTamano() {
        return tamano;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    // TODO: implementar este metodo para poder eliminar registros
    public void eliminar(String nombre) {
        System.out.println("Metodo eliminar: no implementado todavia");
        // TODO: buscar el nodo con ese nombre y quitarlo de la lista
    }

    // TODO: implementar busqueda por nombre
    public RegistroSalud buscarPorNombre(String nombre) {
        // TODO: recorrer la lista y comparar nombres
        return null;
    }

    // Convierte la lista a un arreglo de Strings para mostrar en pantalla
    public String[] toStringArray() {
        String[] resultado = new String[tamano];
        NodoSalud actual = cabeza;
        int i = 0;
        while (actual != null) {
            resultado[i] = actual.dato.toString();
            actual = actual.siguiente;
            i++;
        }
        return resultado;
    }
}
