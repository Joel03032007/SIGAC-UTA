package pruebas;

import servicios.ServicioUnidades;

public class PruebaUnidades {
    public static void main(String[] args) {
        ServicioUnidades unidades = new ServicioUnidades();
        unidades.registrar("FISEI", "Facultad de Sistemas");
        unidades.registrar("ISI", "Ingeniería de Software");
        unidades.registrar("IND", "Ingeniería Industrial");

        unidades.agregarDependencia("UTA", "FISEI");
        unidades.agregarDependencia("FISEI", "Software");
        unidades.agregarDependencia("FISEI", "Industrial");

        System.out.println("Árbol general:");
        unidades.mostrarOrganizacion().forEach(System.out::println);
        System.out.println("Preorden: " + unidades.listarPreOrden());
        System.out.println("Inorden: " + unidades.listarEnOrden());
        System.out.println("Postorden: " + unidades.listarPostOrden());
        System.out.println("Eliminado ABB: " + unidades.eliminar("ISI"));
    }
}
