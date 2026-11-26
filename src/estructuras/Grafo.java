package estructuras;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Grafo {
    private final Map<String, Map<String, Integer>> adyacencias = new LinkedHashMap<>();
    private final boolean dirigido;

    public Grafo() {
        this(false);
    }

    public Grafo(boolean dirigido) {
        this.dirigido = dirigido;
    }

    public boolean agregarVertice(String vertice) {
        if (adyacencias.containsKey(vertice)) {
            return false;
        }
        adyacencias.put(vertice, new LinkedHashMap<>());
        return true;
    }

    public boolean conectar(String origen, String destino) {
        return conectar(origen, destino, 1);
    }

    public boolean conectar(String origen, String destino, int peso) {
        if (origen == null || destino == null || origen.equals(destino) || peso <= 0) {
            return false;
        }
        agregarVertice(origen);
        agregarVertice(destino);
        boolean agregada = !adyacencias.get(origen).containsKey(destino);
        adyacencias.get(origen).put(destino, peso);
        if (!dirigido) {
            adyacencias.get(destino).put(origen, peso);
        }
        return agregada;
    }

    public boolean eliminarArista(String origen, String destino) {
        if (!adyacencias.containsKey(origen) || !adyacencias.containsKey(destino)) {
            return false;
        }
        boolean eliminada = adyacencias.get(origen).remove(destino) != null;
        if (!dirigido) {
            adyacencias.get(destino).remove(origen);
        }
        return eliminada;
    }

    public List<String> bfs(String inicio) {
        List<String> recorrido = new ArrayList<>();
        if (!adyacencias.containsKey(inicio)) {
            return recorrido;
        }
        Set<String> visitados = new LinkedHashSet<>();
        Deque<String> cola = new ArrayDeque<>();
        visitados.add(inicio);
        cola.add(inicio);
        while (!cola.isEmpty()) {
            String actual = cola.remove();
            recorrido.add(actual);
            for (String vecino : adyacencias.get(actual).keySet()) {
                if (visitados.add(vecino)) {
                    cola.add(vecino);
                }
            }
        }
        return recorrido;
    }

    public List<String> dfs(String inicio) {
        List<String> recorrido = new ArrayList<>();
        if (!adyacencias.containsKey(inicio)) {
            return recorrido;
        }
        dfs(inicio, new LinkedHashSet<>(), recorrido);
        return recorrido;
    }

    private void dfs(String actual, Set<String> visitados, List<String> recorrido) {
        visitados.add(actual);
        recorrido.add(actual);
        for (String vecino : adyacencias.get(actual).keySet()) {
            if (!visitados.contains(vecino)) {
                dfs(vecino, visitados, recorrido);
            }
        }
    }

    public Set<String> noAlcanzablesDesde(String inicio) {
        Set<String> noAlcanzables = new LinkedHashSet<>(adyacencias.keySet());
        noAlcanzables.removeAll(bfs(inicio));
        return noAlcanzables;
    }

    public Set<String> vecinosDe(String vertice) {
        if (!adyacencias.containsKey(vertice)) {
            return new LinkedHashSet<>();
        }
        return new LinkedHashSet<>(adyacencias.get(vertice).keySet());
    }
}
