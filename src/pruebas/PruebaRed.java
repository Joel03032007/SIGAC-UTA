package pruebas;

import servicios.ServicioRed;

public class PruebaRed {
    public static void main(String[] args) {
        ServicioRed red = new ServicioRed();
        red.conectarLaboratorios("PC1", "PC2");
        red.conectarLaboratorios("PC2", "PC3");
        red.conectarLaboratorios("PC4", "PC5");

        System.out.println("BFS: " + red.recorridoBfs("PC1"));
        System.out.println("DFS: " + red.recorridoDfs("PC1"));
        System.out.println("No alcanzables: " + red.equiposNoAlcanzables("PC1"));
        System.out.println("Arista eliminada: " + red.desconectarLaboratorios("PC2", "PC3"));
    }
}
