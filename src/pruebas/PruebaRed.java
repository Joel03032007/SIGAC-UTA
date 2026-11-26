package pruebas;

import servicios.ServicioRed;

public class PruebaRed {
    public static void main(String[] args) {
        FormatoPrueba.titulo("PRUEBA DE RED DE LABORATORIOS");
        ServicioRed red = new ServicioRed();
        red.conectarLaboratorios("PC1", "PC2");
        red.conectarLaboratorios("PC2", "PC3");
        red.conectarLaboratorios("PC4", "PC5");

        FormatoPrueba.lista("Recorrido BFS", red.recorridoBfs("PC1"));
        FormatoPrueba.lista("Recorrido DFS", red.recorridoDfs("PC1"));
        FormatoPrueba.lista("Equipos no alcanzables", red.equiposNoAlcanzables("PC1").stream().sorted().toList());
        FormatoPrueba.resultado("Conexión eliminada", red.desconectarLaboratorios("PC2", "PC3"));
    }
}
