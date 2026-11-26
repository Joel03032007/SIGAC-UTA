package estructuras;

import java.util.ArrayList;
import java.util.List;

public class ArbolBinarioBusqueda<T extends Comparable<T>> {
    private Nodo<T> raiz;

    public boolean insertar(T valor) {
        if (raiz == null) {
            raiz = new Nodo<>(valor);
            return true;
        }
        Nodo<T> actual = raiz;
        while (true) {
            int comparacion = valor.compareTo(actual.valor);
            if (comparacion == 0) {
                return false;
            }
            if (comparacion < 0) {
                if (actual.izquierdo == null) {
                    actual.izquierdo = new Nodo<>(valor);
                    return true;
                }
                actual = actual.izquierdo;
            } else {
                if (actual.derecho == null) {
                    actual.derecho = new Nodo<>(valor);
                    return true;
                }
                actual = actual.derecho;
            }
        }
    }

    public T buscar(T valor) {
        Nodo<T> actual = raiz;
        while (actual != null) {
            int comparacion = valor.compareTo(actual.valor);
            if (comparacion == 0) {
                return actual.valor;
            }
            actual = comparacion < 0 ? actual.izquierdo : actual.derecho;
        }
        return null;
    }

    public List<T> enOrden() {
        List<T> resultado = new ArrayList<>();
        recorrerEnOrden(raiz, resultado);
        return resultado;
    }

    private void recorrerEnOrden(Nodo<T> nodo, List<T> resultado) {
        if (nodo == null) {
            return;
        }
        recorrerEnOrden(nodo.izquierdo, resultado);
        resultado.add(nodo.valor);
        recorrerEnOrden(nodo.derecho, resultado);
    }

    private static class Nodo<T> {
        private final T valor;
        private Nodo<T> izquierdo;
        private Nodo<T> derecho;

        private Nodo(T valor) {
            this.valor = valor;
        }
    }
}
