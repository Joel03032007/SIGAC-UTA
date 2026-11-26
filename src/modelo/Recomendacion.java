package modelo;

public class Recomendacion implements Comparable<Recomendacion> {
    private final String nombre;
    private final int amigosEnComun;

    public Recomendacion(String nombre, int amigosEnComun) {
        this.nombre = nombre;
        this.amigosEnComun = amigosEnComun;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public int compareTo(Recomendacion otra) {
        int comparacion = Integer.compare(otra.amigosEnComun, amigosEnComun);
        return comparacion != 0 ? comparacion : nombre.compareToIgnoreCase(otra.nombre);
    }

    @Override
    public String toString() {
        return nombre + " | Amigos en común: " + amigosEnComun;
    }
}
