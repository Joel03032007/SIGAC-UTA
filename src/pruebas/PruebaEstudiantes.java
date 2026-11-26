package pruebas;

import servicios.ServicioEstudiantes;

public class PruebaEstudiantes {
    public static void main(String[] args) {
        FormatoPrueba.titulo("PRUEBA DE ESTUDIANTES");
        ServicioEstudiantes estudiantes = new ServicioEstudiantes();
        estudiantes.registrar(50, "Ana", "Software");
        estudiantes.registrar(30, "Beto", "Industrial");
        estudiantes.registrar(70, "Carla", "Electrónica");

        FormatoPrueba.resultado("Búsqueda secuencial", estudiantes.buscarPorMatricula(30));
        FormatoPrueba.resultado("Búsqueda en ABB", estudiantes.buscarEnArbol(30));
        FormatoPrueba.resultado("Duplicado aceptado", estudiantes.registrar(30, "Otro", "Otra"));
        estudiantes.actualizar(50, "Ana Torres", "Software");
        FormatoPrueba.resultado("Estudiante actualizado", estudiantes.buscarPorMatricula(50));
        FormatoPrueba.resultado("Estudiante eliminado", estudiantes.eliminar(70));
        FormatoPrueba.lista("Lista final", estudiantes.listar());
    }
}
