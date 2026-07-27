class Nodo {
    int valor;
    Nodo izquierdo, derecho;

    public Nodo(int valor) {
        this.valor = valor;
        izquierdo = derecho = null;
    }
}
public class ArbolBinario {
    Nodo raiz;

    //Inserción de nodos 
    public void insertar(int valor) {
        raiz = insertarRecursivo(raiz, valor);
    }

    private Nodo insertarRecursivo(Nodo nodo, int valor) {
        if (nodo == null) {
            return new Nodo(valor);
        }
        if (valor < nodo.valor) {
            nodo.izquierdo = insertarRecursivo(nodo.izquierdo, valor);
        } else if (valor > nodo.valor) {
            nodo.derecho = insertarRecursivo(nodo.derecho, valor);
        }
        return nodo;
    }

    // Búsqueda Secuencial
    public boolean busquedaSecuencial(Nodo nodo, int objetivo) {
        if (nodo == null) {
            return false;
        }
        if (nodo.valor == objetivo) {
            return true;
        }
        // Busca en el subárbol izquierdo y luego en el derecho, secuencialmente
        return busquedaSecuencial(nodo.izquierdo, objetivo) || busquedaSecuencial(nodo.derecho, objetivo);
    }
}


