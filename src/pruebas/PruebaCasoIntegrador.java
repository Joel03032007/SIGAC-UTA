package pruebas;

import servicios.ServicioAtencion;
import servicios.ServicioEstudiantes;
import servicios.ServicioRed;

public class PruebaCasoIntegrador {
    public static void main(String[] args) {
        FormatoPrueba.titulo("PRUEBA DEL CASO INTEGRADOR");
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

        for (int i = 1; i <= 6; i++) {
            red.agregarEquipo("PC" + i);
        }
        red.conectarLaboratorios("PC1", "PC2", 5);
        red.conectarLaboratorios("PC2", "PC3", 2);
        red.conectarLaboratorios("PC4", "PC5", 4);

        FormatoPrueba.lista("ABB en orden", estudiantes.listarEnOrdenArbol());
        FormatoPrueba.resultado("Eliminar matrícula 30", estudiantes.eliminar(30));
        FormatoPrueba.lista("ABB actualizado", estudiantes.listarEnOrdenArbol());

        estudiantes.registrar(90, "Estudiante 90", "Software");
        FormatoPrueba.resultado("Deshacer última alta", estudiantes.deshacer());

        atencion.registrarSolicitud(50, "Solicitud A");
        atencion.registrarSolicitud(70, "Solicitud B");
        FormatoPrueba.resultado("Atención FIFO", atencion.atenderSiguiente());
        FormatoPrueba.resultado("Historial LIFO", atencion.recuperarUltimaOperacion());

        FormatoPrueba.lista("BFS desde PC1", red.recorridoBfs("PC1"));
        FormatoPrueba.lista("No alcanzables desde PC1", red.equiposNoAlcanzables("PC1").stream().sorted().toList());
        FormatoPrueba.lista("Recomendaciones para Ana", red.recomendaciones("Ana"));
        FormatoPrueba.resultado("Eliminar conexión PC2-PC3", red.desconectarLaboratorios("PC2", "PC3"));
        FormatoPrueba.lista("No alcanzables actualizados", red.equiposNoAlcanzables("PC1").stream().sorted().toList());
    }
}
