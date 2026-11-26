package modelo;

public class SolicitudAtencion {
    private final int matricula;
    private final String detalle;

    public SolicitudAtencion(int matricula, String detalle) {
        this.matricula = matricula;
        this.detalle = detalle;
    }

    @Override
    public String toString() {
        return "Matrícula: " + matricula + " | Solicitud: " + detalle;
    }
}
