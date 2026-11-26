package pruebas;

import servicios.ServicioAtencion;
import servicios.ServicioEstudiantes;
import servicios.ServicioRed;

public class PruebaCasoIntegrador {
    public static void main(String[] args) {
        ServicioEstudiantes estudiantes = new ServicioEstudiantes();
        ServicioAtencion atencion = new ServicioAtencion();
        ServicioRed red = new ServicioRed();
        int[] matriculas = {50, 30, 70, 20, 40, 60, 80};

        for (int matricula : matriculas) {
            estudiantes.registrar(matricula, "Estudiante " + matricula, "Software");
        }

        red.registrarAmistad("Ana", "Beto");
        red.registrarAmistad("Ana", "Carla");
        red.registrarAmistad("Beto", "Diego");
        red.registrarAmistad("Carla", "Diego");
        red.registrarAmistad("Carla", "Elena");

        red.conectarLaboratorios("PC1", "PC2");
        red.conectarLaboratorios("PC2", "PC3");
        red.conectarLaboratorios("PC4", "PC5");

        System.out.println("ABB en orden: " + estudiantes.listarEnOrdenArbol());
        System.out.println("Eliminar 30: " + estudiantes.eliminar(30));
        System.out.println("ABB actualizado: " + estudiantes.listarEnOrdenArbol());

        atencion.registrarSolicitud(50, "Solicitud A");
        atencion.registrarSolicitud(70, "Solicitud B");
        System.out.println("FIFO: " + atencion.atenderSiguiente());
        System.out.println("LIFO: " + atencion.recuperarUltimaOperacion());

        System.out.println("BFS desde PC1: " + red.recorridoBfs("PC1"));
        System.out.println("No alcanzables desde PC1: " + red.equiposNoAlcanzables("PC1"));
        System.out.println("Recomendaciones para Ana: " + red.recomendaciones("Ana"));
        System.out.println("Eliminar PC2-PC3: " + red.desconectarLaboratorios("PC2", "PC3"));
        System.out.println("No alcanzables actualizados: " + red.equiposNoAlcanzables("PC1"));
    }
}
