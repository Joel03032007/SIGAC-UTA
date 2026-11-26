package servicios;

import estructuras.ListaEnlazada;
import estructuras.ArbolBinarioBusqueda;
import estructuras.VectorEstudiantes;
import modelo.Estudiante;

import java.util.List;

public class ServicioEstudiantes {
    private final VectorEstudiantes vector = new VectorEstudiantes();
    private final ListaEnlazada<Estudiante> lista = new ListaEnlazada<>();
    private final ArbolBinarioBusqueda<Estudiante> indice = new ArbolBinarioBusqueda<>();

    public boolean registrar(int matricula, String nombre, String carrera) {
        if (buscarPorMatricula(matricula) != null) {
            return false;
        }
        Estudiante estudiante = new Estudiante(matricula, nombre, carrera);
        vector.agregar(estudiante);
        lista.agregar(estudiante);
        indice.insertar(estudiante);
        return true;
    }

    public Estudiante buscarPorMatricula(int matricula) {
        return vector.buscarPorMatricula(matricula);
    }

    public Estudiante buscarEnArbol(int matricula) {
        return indice.buscar(new Estudiante(matricula, "", ""));
    }

    public boolean actualizar(int matricula, String nombre, String carrera) {
        Estudiante anterior = buscarPorMatricula(matricula);
        if (anterior == null) {
            return false;
        }
        Estudiante actualizado = new Estudiante(matricula, nombre, carrera);
        vector.actualizar(actualizado);
        lista.eliminar(estudiante -> estudiante.getMatricula() == matricula);
        lista.agregar(actualizado);
        indice.eliminar(anterior);
        indice.insertar(actualizado);
        return true;
    }

    public boolean eliminar(int matricula) {
        Estudiante estudiante = buscarPorMatricula(matricula);
        if (estudiante == null) {
            return false;
        }
        vector.eliminar(matricula);
        lista.eliminar(actual -> actual.getMatricula() == matricula);
        indice.eliminar(estudiante);
        return true;
    }

    public List<Estudiante> listar() {
        return lista.comoLista();
    }

    public List<Estudiante> listarEnOrdenArbol() {
        return indice.enOrden();
    }
}
