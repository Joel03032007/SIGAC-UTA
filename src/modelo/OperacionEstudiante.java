package modelo;

public class OperacionEstudiante {
    public enum Tipo {
        REGISTRO,
        ELIMINACION
    }

    private final Tipo tipo;
    private final Estudiante estudiante;

    public OperacionEstudiante(Tipo tipo, Estudiante estudiante) {
        this.tipo = tipo;
        this.estudiante = estudiante;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    @Override
    public String toString() {
        return tipo + ": " + estudiante;
    }
}
