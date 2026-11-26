package pruebas;

import java.util.List;

public class FormatoPrueba {
    public static void titulo(String texto) {
        System.out.println();
        linea();
        System.out.println("  " + texto);
        linea();
    }

    public static void resultado(String etiqueta, Object valor) {
        System.out.println("  " + etiqueta + ": " + valor);
    }

    public static void lista(String etiqueta, List<?> valores) {
        System.out.println("  " + etiqueta + ":");
        for (int i = 0; i < valores.size(); i++) {
            System.out.println("    " + (i + 1) + ". " + valores.get(i));
        }
    }

    public static void linea() {
        System.out.println("----------------------------------------");
    }
}
