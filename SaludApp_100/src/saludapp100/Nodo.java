package saludapp100;

// Nodo para la lista doblemente enlazada
// Tiene puntero al anterior y al siguiente, asi podemos navegar en ambas direcciones
public class Nodo {

    public RegistroSalud dato;
    public Nodo anterior;
    public Nodo siguiente;

    public Nodo(RegistroSalud dato) {
        this.dato = dato;
        this.anterior = null;
        this.siguiente = null;
    }
}
