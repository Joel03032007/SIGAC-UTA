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

    public int comparacionesParaBuscar(T valor) {
        int comparaciones = 0;
        Nodo<T> actual = raiz;
        while (actual != null) {
            comparaciones++;
            int comparacion = valor.compareTo(actual.valor);
            if (comparacion == 0) {
                return comparaciones;
            }
            actual = comparacion < 0 ? actual.izquierdo : actual.derecho;
        }
        return comparaciones;
    }

    public List<T> enOrden() {
        List<T> resultado = new ArrayList<>();
        recorrerEnOrden(raiz, resultado);
        return resultado;
    }

    public boolean eliminar(T valor) {
        if (buscar(valor) == null) {
            return false;
        }
        raiz = eliminar(raiz, valor);
        return true;
    }

    public List<T> preOrden() {
        List<T> resultado = new ArrayList<>();
        recorrerPreOrden(raiz, resultado);
        return resultado;
    }

    public List<T> postOrden() {
        List<T> resultado = new ArrayList<>();
        recorrerPostOrden(raiz, resultado);
        return resultado;
    }

    private Nodo<T> eliminar(Nodo<T> nodo, T valor) {
        int comparacion = valor.compareTo(nodo.valor);
        if (comparacion < 0) {
            nodo.izquierdo = eliminar(nodo.izquierdo, valor);
        } else if (comparacion > 0) {
            nodo.derecho = eliminar(nodo.derecho, valor);
        } else if (nodo.izquierdo == null) {
            return nodo.derecho;
        } else if (nodo.derecho == null) {
            return nodo.izquierdo;
        } else {
            Nodo<T> sucesor = minimo(nodo.derecho);
            nodo.valor = sucesor.valor;
            nodo.derecho = eliminar(nodo.derecho, sucesor.valor);
        }
        return nodo;
    }

    private Nodo<T> minimo(Nodo<T> nodo) {
        while (nodo.izquierdo != null) {
            nodo = nodo.izquierdo;
        }
        return nodo;
    }

    private void recorrerPreOrden(Nodo<T> nodo, List<T> resultado) {
        if (nodo == null) {
            return;
        }
        resultado.add(nodo.valor);
        recorrerPreOrden(nodo.izquierdo, resultado);
        recorrerPreOrden(nodo.derecho, resultado);
    }

    private void recorrerEnOrden(Nodo<T> nodo, List<T> resultado) {
        if (nodo == null) {
            return;
        }
        recorrerEnOrden(nodo.izquierdo, resultado);
        resultado.add(nodo.valor);
        recorrerEnOrden(nodo.derecho, resultado);
    }

    private void recorrerPostOrden(Nodo<T> nodo, List<T> resultado) {
        if (nodo == null) {
            return;
        }
        recorrerPostOrden(nodo.izquierdo, resultado);
        recorrerPostOrden(nodo.derecho, resultado);
        resultado.add(nodo.valor);
    }

    private static class Nodo<T> {
        private T valor;
        private Nodo<T> izquierdo;
        private Nodo<T> derecho;

        private Nodo(T valor) {
            this.valor = valor;
        }
    }
}
