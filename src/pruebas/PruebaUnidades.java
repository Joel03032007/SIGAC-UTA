package pruebas;

import servicios.ServicioUnidades;

public class PruebaUnidades {
    public static void main(String[] args) {
        FormatoPrueba.titulo("PRUEBA DE ORGANIZACIÓN ACADÉMICA");
        ServicioUnidades unidades = new ServicioUnidades();
        unidades.registrar("FISEI", "Facultad de Sistemas");
        unidades.registrar("ISI", "Ingeniería de Software");
        unidades.registrar("IND", "Ingeniería Industrial");

        unidades.agregarDependencia("UTA", "FISEI");
        unidades.agregarDependencia("FISEI", "Software");
        unidades.agregarDependencia("FISEI", "Industrial");

        FormatoPrueba.lista("Árbol general", unidades.mostrarOrganizacion());
        FormatoPrueba.lista("Recorrido preorden", unidades.listarPreOrden());
        FormatoPrueba.lista("Recorrido inorden", unidades.listarEnOrden());
        FormatoPrueba.lista("Recorrido postorden", unidades.listarPostOrden());
        FormatoPrueba.resultado("Unidad eliminada del ABB", unidades.eliminar("ISI"));
    }
}
