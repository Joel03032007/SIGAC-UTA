package servicios;

import estructuras.ArbolBinarioBusqueda;
import estructuras.ArbolGeneral;
import modelo.UnidadAcademica;

import java.util.List;

public class ServicioUnidades {
    private final ArbolBinarioBusqueda<UnidadAcademica> unidades = new ArbolBinarioBusqueda<>();
    private final ArbolGeneral<String> organizacion = new ArbolGeneral<>("UTA");

    public boolean registrar(String codigo, String nombre) {
        return unidades.insertar(new UnidadAcademica(codigo, nombre));
    }

    public UnidadAcademica buscar(String codigo) {
        return unidades.buscar(new UnidadAcademica(codigo, ""));
    }

    public List<UnidadAcademica> listarEnOrden() {
        return unidades.enOrden();
    }

    public boolean eliminar(String codigo) {
        return unidades.eliminar(new UnidadAcademica(codigo, ""));
    }

    public List<UnidadAcademica> listarPreOrden() {
        return unidades.preOrden();
    }

    public List<UnidadAcademica> listarPostOrden() {
        return unidades.postOrden();
    }

    public boolean agregarDependencia(String padre, String hijo) {
        return organizacion.agregarHijo(padre, hijo);
    }

    public boolean eliminarDependencia(String valor) {
        return organizacion.eliminar(valor);
    }

    public List<String> mostrarOrganizacion() {
        return organizacion.recorrer();
    }
}
