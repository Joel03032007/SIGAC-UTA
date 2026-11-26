package servicios;

import estructuras.Grafo;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ServicioRed {
    private final Grafo laboratorios = new Grafo();
    private final Grafo amistades = new Grafo();

    public boolean conectarLaboratorios(String origen, String destino) {
        return laboratorios.conectar(origen, destino);
    }

    public boolean desconectarLaboratorios(String origen, String destino) {
        return laboratorios.eliminarArista(origen, destino);
    }

    public List<String> recorridoBfs(String inicio) {
        return laboratorios.bfs(inicio);
    }

    public boolean registrarAmistad(String persona, String amiga) {
        return amistades.conectar(persona, amiga);
    }

    public Set<String> recomendaciones(String persona) {
        Set<String> recomendaciones = new HashSet<>();
        Set<String> amigosDirectos = amistades.vecinosDe(persona);
        for (String amigo : amigosDirectos) {
            recomendaciones.addAll(amistades.vecinosDe(amigo));
        }
        recomendaciones.remove(persona);
        recomendaciones.removeAll(amigosDirectos);
        return recomendaciones;
    }
}
