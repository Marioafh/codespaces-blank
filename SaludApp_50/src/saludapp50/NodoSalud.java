package saludapp50;

// Nodo para la lista simplemente enlazada
public class NodoSalud {

    RegistroSalud dato;
    NodoSalud siguiente;

    public NodoSalud(RegistroSalud dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}
