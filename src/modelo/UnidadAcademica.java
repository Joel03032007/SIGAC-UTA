package modelo;

public class UnidadAcademica implements Comparable<UnidadAcademica> {
    private final String codigo;
    private final String nombre;

    public UnidadAcademica(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    @Override
    public int compareTo(UnidadAcademica otra) {
        return codigo.compareToIgnoreCase(otra.codigo);
    }

    @Override
    public String toString() {
        return codigo + " | " + nombre;
    }
}
