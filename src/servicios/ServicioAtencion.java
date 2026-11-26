package servicios;

import estructuras.Cola;
import estructuras.Pila;
import modelo.SolicitudAtencion;

public class ServicioAtencion {
    private final Cola<SolicitudAtencion> pendientes = new Cola<>();
    private final Pila<String> historial = new Pila<>();

    public void registrarSolicitud(int matricula, String detalle) {
        pendientes.encolar(new SolicitudAtencion(matricula, detalle));
        historial.apilar("Solicitud registrada para matrícula " + matricula);
    }

    public SolicitudAtencion atenderSiguiente() {
        SolicitudAtencion solicitud = pendientes.desencolar();
        if (solicitud != null) {
            historial.apilar("Solicitud atendida: " + solicitud);
        }
        return solicitud;
    }

    public String recuperarUltimaOperacion() {
        return historial.desapilar();
    }

    public int pendientes() {
        return pendientes.tamano();
    }
}
