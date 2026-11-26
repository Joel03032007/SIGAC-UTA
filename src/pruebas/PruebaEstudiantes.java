package pruebas;

import servicios.ServicioEstudiantes;

public class PruebaEstudiantes {
    public static void main(String[] args) {
        ServicioEstudiantes estudiantes = new ServicioEstudiantes();
        estudiantes.registrar(50, "Ana", "Software");
        estudiantes.registrar(30, "Beto", "Industrial");
        estudiantes.registrar(70, "Carla", "Electrónica");

        System.out.println("Secuencial: " + estudiantes.buscarPorMatricula(30));
        System.out.println("ABB: " + estudiantes.buscarEnArbol(30));
        System.out.println("Duplicado aceptado: " + estudiantes.registrar(30, "Otro", "Otra"));
        estudiantes.actualizar(50, "Ana Torres", "Software");
        System.out.println("Actualizado: " + estudiantes.buscarPorMatricula(50));
        System.out.println("Eliminado: " + estudiantes.eliminar(70));
        estudiantes.listar().forEach(System.out::println);
    }
}
