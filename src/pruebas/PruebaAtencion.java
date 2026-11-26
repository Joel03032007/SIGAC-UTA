package pruebas;

import servicios.ServicioAtencion;

public class PruebaAtencion {
    public static void main(String[] args) {
        ServicioAtencion atencion = new ServicioAtencion();
        atencion.registrarSolicitud(50, "Préstamo de laboratorio");
        atencion.registrarSolicitud(30, "Cambio de paralelo");

        System.out.println("Atendido FIFO: " + atencion.atenderSiguiente());
        System.out.println("Última operación LIFO: " + atencion.recuperarUltimaOperacion());
        System.out.println("Pendientes: " + atencion.pendientes());
    }
}
