package servicios;

import estructuras.ListaEnlazada;
import estructuras.ArbolBinarioBusqueda;
import estructuras.VectorEstudiantes;
import estructuras.Pila;
import modelo.Estudiante;
import modelo.OperacionEstudiante;

import java.util.List;

public class ServicioEstudiantes {
    private final VectorEstudiantes vector = new VectorEstudiantes();
    private final ListaEnlazada<Estudiante> lista = new ListaEnlazada<>();
    private final ArbolBinarioBusqueda<Estudiante> indice = new ArbolBinarioBusqueda<>();
    private final Pila<OperacionEstudiante> historial = new Pila<>();

    public boolean registrar(int matricula, String nombre, String carrera) {
        if (buscarPorMatricula(matricula) != null) {
            return false;
        }
        Estudiante estudiante = new Estudiante(matricula, nombre, carrera);
        agregarEnEstructuras(estudiante);
        historial.apilar(new OperacionEstudiante(OperacionEstudiante.Tipo.REGISTRO, estudiante));
        return true;
    }

    public Estudiante buscarPorMatricula(int matricula) {
        return vector.buscarPorMatricula(matricula);
    }

    public Estudiante buscarEnArbol(int matricula) {
        return indice.buscar(new Estudiante(matricula, "", ""));
    }

    public String compararBusqueda(int matricula) {
        Estudiante secuencial = buscarPorMatricula(matricula);
        Estudiante arbol = buscarEnArbol(matricula);
        int comparacionesSecuencial = vector.comparacionesParaBuscar(matricula);
        int comparacionesArbol = indice.comparacionesParaBuscar(new Estudiante(matricula, "", ""));
        if (secuencial == null || arbol == null) {
            return "No se encontró la matrícula " + matricula + ". Vector: " + comparacionesSecuencial + " comparaciones | ABB: " + comparacionesArbol + " comparaciones.";
        }
        return "Estudiante encontrado: " + secuencial + "\n  Vector secuencial: " + comparacionesSecuencial + " comparaciones\n  ABB: " + comparacionesArbol + " comparaciones";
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
        quitarDeEstructuras(estudiante);
        historial.apilar(new OperacionEstudiante(OperacionEstudiante.Tipo.ELIMINACION, estudiante));
        return true;
    }

    public List<Estudiante> listar() {
        return lista.comoLista();
    }

    public List<Estudiante> listarEnOrdenArbol() {
        return indice.enOrden();
    }

    public OperacionEstudiante deshacer() {
        OperacionEstudiante operacion = historial.desapilar();
        if (operacion == null) {
            return null;
        }
        if (operacion.getTipo() == OperacionEstudiante.Tipo.REGISTRO) {
            quitarDeEstructuras(operacion.getEstudiante());
        } else {
            agregarEnEstructuras(operacion.getEstudiante());
        }
        return operacion;
    }

    private void agregarEnEstructuras(Estudiante estudiante) {
        vector.agregar(estudiante);
        lista.agregar(estudiante);
        indice.insertar(estudiante);
    }

    private void quitarDeEstructuras(Estudiante estudiante) {
        vector.eliminar(estudiante.getMatricula());
        lista.eliminar(actual -> actual.getMatricula() == estudiante.getMatricula());
        indice.eliminar(estudiante);
    }
}
