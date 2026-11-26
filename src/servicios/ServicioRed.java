package servicios;

import estructuras.Grafo;
import modelo.Recomendacion;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ServicioRed {
    private final Grafo laboratorios = new Grafo(true);
    private final Grafo amistades = new Grafo();

    public boolean agregarEquipo(String equipo) {
        return laboratorios.agregarVertice(equipo);
    }

    public boolean conectarLaboratorios(String origen, String destino, int peso) {
        return laboratorios.conectar(origen, destino, peso);
    }

    public boolean desconectarLaboratorios(String origen, String destino) {
        return laboratorios.eliminarArista(origen, destino);
    }

    public List<String> recorridoBfs(String inicio) {
        return laboratorios.bfs(inicio);
    }

    public List<String> recorridoDfs(String inicio) {
        return laboratorios.dfs(inicio);
    }

    public Set<String> equiposNoAlcanzables(String inicio) {
        return laboratorios.noAlcanzablesDesde(inicio);
    }

    public boolean registrarAmistad(String persona, String amiga) {
        return amistades.conectar(persona, amiga);
    }

    public List<Recomendacion> recomendaciones(String persona) {
        Map<String, Integer> coincidencias = new HashMap<>();
        Set<String> amigosDirectos = amistades.vecinosDe(persona);
        for (String amigo : amigosDirectos) {
            for (String candidato : amistades.vecinosDe(amigo)) {
                if (!candidato.equals(persona) && !amigosDirectos.contains(candidato)) {
                    coincidencias.put(candidato, coincidencias.getOrDefault(candidato, 0) + 1);
                }
            }
        }
        List<Recomendacion> recomendaciones = new java.util.ArrayList<>();
        for (Map.Entry<String, Integer> entrada : coincidencias.entrySet()) {
            recomendaciones.add(new Recomendacion(entrada.getKey(), entrada.getValue()));
        }
        java.util.Collections.sort(recomendaciones);
        return recomendaciones;
    }
}
