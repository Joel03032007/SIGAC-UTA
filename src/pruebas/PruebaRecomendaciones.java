package pruebas;

import servicios.ServicioRed;

public class PruebaRecomendaciones {
    public static void main(String[] args) {
        ServicioRed red = new ServicioRed();
        red.registrarAmistad("Ana", "Beto");
        red.registrarAmistad("Ana", "Carla");
        red.registrarAmistad("Beto", "Diego");
        red.registrarAmistad("Carla", "Diego");
        red.registrarAmistad("Carla", "Elena");

        red.recomendaciones("Ana").forEach(System.out::println);
    }
}
