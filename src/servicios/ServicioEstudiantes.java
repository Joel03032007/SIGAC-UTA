package servicios;

import estructuras.ListaEnlazada;
import modelo.Estudiante;

import java.util.List;

public class ServicioEstudiantes {
    private final ListaEnlazada<Estudiante> estudiantes = new ListaEnlazada<>();

    public boolean registrar(int matricula, String nombre, String carrera) {
        if (buscarPorMatricula(matricula) != null) {
            return false;
        }
        estudiantes.agregar(new Estudiante(matricula, nombre, carrera));
        return true;
    }

    public Estudiante buscarPorMatricula(int matricula) {
        return estudiantes.buscar(estudiante -> estudiante.getMatricula() == matricula);
    }

    public boolean eliminar(int matricula) {
        return estudiantes.eliminar(estudiante -> estudiante.getMatricula() == matricula);
    }

    public List<Estudiante> listar() {
        return estudiantes.comoLista();
    }
}
