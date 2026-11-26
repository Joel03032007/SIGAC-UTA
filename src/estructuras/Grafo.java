package estructuras;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Grafo {
    private final Map<String, Set<String>> adyacencias = new HashMap<>();

    public void agregarVertice(String vertice) {
        adyacencias.putIfAbsent(vertice, new HashSet<>());
    }

    public boolean conectar(String origen, String destino) {
        agregarVertice(origen);
        agregarVertice(destino);
        boolean nuevaConexion = adyacencias.get(origen).add(destino);
        adyacencias.get(destino).add(origen);
        return nuevaConexion;
    }

    public boolean eliminarArista(String origen, String destino) {
        if (!adyacencias.containsKey(origen) || !adyacencias.containsKey(destino)) {
            return false;
        }
        boolean eliminada = adyacencias.get(origen).remove(destino);
        adyacencias.get(destino).remove(origen);
        return eliminada;
    }

    public List<String> bfs(String inicio) {
        List<String> recorrido = new ArrayList<>();
        if (!adyacencias.containsKey(inicio)) {
            return recorrido;
        }
        Set<String> visitados = new HashSet<>();
        Deque<String> cola = new ArrayDeque<>();
        cola.add(inicio);
        visitados.add(inicio);
        while (!cola.isEmpty()) {
            String actual = cola.remove();
            recorrido.add(actual);
            for (String vecino : adyacencias.get(actual)) {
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
        dfs(inicio, new HashSet<>(), recorrido);
        return recorrido;
    }

    public Set<String> noAlcanzablesDesde(String inicio) {
        Set<String> noAlcanzables = new HashSet<>(adyacencias.keySet());
        noAlcanzables.removeAll(bfs(inicio));
        return noAlcanzables;
    }

    private void dfs(String actual, Set<String> visitados, List<String> recorrido) {
        visitados.add(actual);
        recorrido.add(actual);
        for (String vecino : adyacencias.get(actual)) {
            if (!visitados.contains(vecino)) {
                dfs(vecino, visitados, recorrido);
            }
        }
    }

    public Set<String> vecinosDe(String vertice) {
        return new HashSet<>(adyacencias.getOrDefault(vertice, Set.of()));
    }
}
