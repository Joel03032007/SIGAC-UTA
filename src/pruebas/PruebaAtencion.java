package pruebas;

import servicios.ServicioAtencion;

public class PruebaAtencion {
    public static void main(String[] args) {
        FormatoPrueba.titulo("PRUEBA DE ATENCIÓN E HISTORIAL");
        ServicioAtencion atencion = new ServicioAtencion();
        atencion.registrarSolicitud(50, "Préstamo de laboratorio");
        atencion.registrarSolicitud(30, "Cambio de paralelo");

        FormatoPrueba.resultado("Atendido por FIFO", atencion.atenderSiguiente());
        FormatoPrueba.resultado("Última operación LIFO", atencion.recuperarUltimaOperacion());
        FormatoPrueba.resultado("Solicitudes pendientes", atencion.pendientes());
    }
}
