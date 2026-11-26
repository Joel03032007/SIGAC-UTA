package estructuras;

import modelo.Estudiante;

import java.util.ArrayList;
import java.util.List;

public class VectorEstudiantes {
    private Estudiante[] datos = new Estudiante[5];
    private int tamano;

    public void agregar(Estudiante estudiante) {
        asegurarCapacidad();
        datos[tamano++] = estudiante;
    }

    public Estudiante buscarPorMatricula(int matricula) {
        for (int i = 0; i < tamano; i++) {
            if (datos[i].getMatricula() == matricula) {
                return datos[i];
            }
        }
        return null;
    }

    public int comparacionesParaBuscar(int matricula) {
        int comparaciones = 0;
        for (int i = 0; i < tamano; i++) {
            comparaciones++;
            if (datos[i].getMatricula() == matricula) {
                return comparaciones;
            }
        }
        return comparaciones;
    }

    public boolean actualizar(Estudiante estudiante) {
        for (int i = 0; i < tamano; i++) {
            if (datos[i].getMatricula() == estudiante.getMatricula()) {
                datos[i] = estudiante;
                return true;
            }
        }
        return false;
    }

    public boolean eliminar(int matricula) {
        for (int i = 0; i < tamano; i++) {
            if (datos[i].getMatricula() == matricula) {
                for (int j = i; j < tamano - 1; j++) {
                    datos[j] = datos[j + 1];
                }
                datos[--tamano] = null;
                return true;
            }
        }
        return false;
    }

    public List<Estudiante> comoLista() {
        List<Estudiante> resultado = new ArrayList<>();
        for (int i = 0; i < tamano; i++) {
            resultado.add(datos[i]);
        }
        return resultado;
    }

    private void asegurarCapacidad() {
        if (tamano < datos.length) {
            return;
        }
        Estudiante[] nuevo = new Estudiante[datos.length * 2];
        System.arraycopy(datos, 0, nuevo, 0, datos.length);
        datos = nuevo;
    }
}
