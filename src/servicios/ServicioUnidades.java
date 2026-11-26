package servicios;

import estructuras.ArbolBinarioBusqueda;
import modelo.UnidadAcademica;

import java.util.List;

public class ServicioUnidades {
    private final ArbolBinarioBusqueda<UnidadAcademica> unidades = new ArbolBinarioBusqueda<>();

    public boolean registrar(String codigo, String nombre) {
        return unidades.insertar(new UnidadAcademica(codigo, nombre));
    }

    public UnidadAcademica buscar(String codigo) {
        return unidades.buscar(new UnidadAcademica(codigo, ""));
    }

    public List<UnidadAcademica> listarEnOrden() {
        return unidades.enOrden();
    }
}
