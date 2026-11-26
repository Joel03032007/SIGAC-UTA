package estructuras;

import java.util.ArrayList;
import java.util.List;

public class ArbolGeneral<T> {
    private final Nodo<T> raiz;

    public ArbolGeneral(T valorRaiz) {
        raiz = new Nodo<>(valorRaiz);
    }

    public boolean agregarHijo(T padre, T hijo) {
        Nodo<T> nodoPadre = buscar(raiz, padre);
        if (nodoPadre == null || buscar(raiz, hijo) != null) {
            return false;
        }
        nodoPadre.hijos.add(new Nodo<>(hijo));
        return true;
    }

    public List<String> recorrer() {
        List<String> resultado = new ArrayList<>();
        recorrer(raiz, "", resultado);
        return resultado;
    }

    public boolean eliminar(T valor) {
        return eliminar(raiz, valor);
    }

    private boolean eliminar(Nodo<T> padre, T valor) {
        for (int i = 0; i < padre.hijos.size(); i++) {
            Nodo<T> hijo = padre.hijos.get(i);
            if (hijo.valor.equals(valor)) {
                padre.hijos.remove(i);
                return true;
            }
            if (eliminar(hijo, valor)) {
                return true;
            }
        }
        return false;
    }

    private Nodo<T> buscar(Nodo<T> actual, T valor) {
        if (actual.valor.equals(valor)) {
            return actual;
        }
        for (Nodo<T> hijo : actual.hijos) {
            Nodo<T> encontrado = buscar(hijo, valor);
            if (encontrado != null) {
                return encontrado;
            }
        }
        return null;
    }

    private void recorrer(Nodo<T> actual, String sangria, List<String> resultado) {
        resultado.add(sangria + actual.valor);
        for (Nodo<T> hijo : actual.hijos) {
            recorrer(hijo, sangria + "  ", resultado);
        }
    }

    private static class Nodo<T> {
        private final T valor;
        private final List<Nodo<T>> hijos = new ArrayList<>();

        private Nodo(T valor) {
            this.valor = valor;
        }
    }
}
