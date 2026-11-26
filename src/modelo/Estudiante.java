package modelo;

public class Estudiante implements Comparable<Estudiante> {
    private final int matricula;
    private final String nombre;
    private final String carrera;

    public Estudiante(int matricula, String nombre, String carrera) {
        this.matricula = matricula;
        this.nombre = nombre;
        this.carrera = carrera;
    }

    public int getMatricula() {
        return matricula;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCarrera() {
        return carrera;
    }

    @Override
    public int compareTo(Estudiante otro) {
        return Integer.compare(matricula, otro.matricula);
    }

    @Override
    public String toString() {
        return "Matrícula: " + matricula + " | Nombre: " + nombre + " | Carrera: " + carrera;
    }
}
