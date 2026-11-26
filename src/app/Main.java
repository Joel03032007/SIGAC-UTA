package app;

import modelo.Estudiante;
import modelo.OperacionEstudiante;
import modelo.Recomendacion;
import servicios.ServicioAtencion;
import servicios.ServicioEstudiantes;
import servicios.ServicioRed;
import servicios.ServicioUnidades;

import java.util.List;
import java.util.Scanner;

public class Main {
    private final Scanner entrada = new Scanner(System.in);
    private final ServicioEstudiantes estudiantes = new ServicioEstudiantes();
    private final ServicioAtencion atencion = new ServicioAtencion();
    private final ServicioUnidades unidades = new ServicioUnidades();
    private final ServicioRed red = new ServicioRed();

    public static void main(String[] args) {
        new Main().ejecutar();
    }

    private void ejecutar() {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Opción: ");
            procesarOpcion(opcion);
        } while (opcion != 0);
    }

    private void mostrarMenu() {
        linea();
        System.out.println("                 SIGAC - UTA");
        System.out.println("       Sistema de Gestión Académica");
        linea();
        System.out.println("  [1] Gestionar estudiantes");
        System.out.println("  [2] Atención e historial");
        System.out.println("  [3] Organización académica");
        System.out.println("  [4] Red de laboratorios");
        System.out.println("  [5] Recomendaciones");
        System.out.println("  [0] Salir");
        linea();
    }

    private void procesarOpcion(int opcion) {
        switch (opcion) {
            case 1 -> menuEstudiantes();
            case 2 -> menuAtencion();
            case 3 -> menuUnidades();
            case 4 -> menuLaboratorios();
            case 5 -> menuRecomendaciones();
            case 0 -> System.out.println("Hasta luego.");
            default -> System.out.println("Opción no válida.");
        }
    }

    private void menuEstudiantes() {
        encabezado("GESTIÓN DE ESTUDIANTES");
        System.out.println("  [1] Registrar estudiante");
        System.out.println("  [2] Comparar búsqueda: vector y ABB");
        System.out.println("  [3] Actualizar estudiante");
        System.out.println("  [4] Eliminar estudiante");
        System.out.println("  [5] Listar estudiantes");
        System.out.println("  [6] Deshacer última alta o baja");
        int opcion = leerEntero("Opción: ");
        if (opcion == 1) {
            int matricula = leerEntero("Matrícula: ");
            String nombre = leerTexto("Nombre: ");
            String carrera = leerTexto("Carrera: ");
            if (estudiantes.registrar(matricula, nombre, carrera)) {
                agregarEstudianteAHierarquia(new Estudiante(matricula, nombre, carrera));
                System.out.println("Registrado.");
            } else {
                System.out.println("La matrícula ya existe.");
            }
        } else if (opcion == 2) {
            mostrar(estudiantes.compararBusqueda(leerEntero("Matrícula: ")));
        } else if (opcion == 3) {
            int matricula = leerEntero("Matrícula: ");
            Estudiante anterior = estudiantes.buscarPorMatricula(matricula);
            String nombre = leerTexto("Nombre nuevo: ");
            String carrera = leerTexto("Carrera nueva: ");
            if (estudiantes.actualizar(matricula, nombre, carrera)) {
                unidades.eliminarDependencia(anterior.toString());
                agregarEstudianteAHierarquia(new Estudiante(matricula, nombre, carrera));
                System.out.println("Actualizado.");
            } else {
                System.out.println("No encontrado.");
            }
        } else if (opcion == 4) {
            int matricula = leerEntero("Matrícula: ");
            Estudiante estudiante = estudiantes.buscarPorMatricula(matricula);
            if (estudiantes.eliminar(matricula)) {
                unidades.eliminarDependencia(estudiante.toString());
                System.out.println("Eliminado.");
            } else {
                System.out.println("No encontrado.");
            }
        } else if (opcion == 5) {
            mostrarLista(estudiantes.listar());
        } else if (opcion == 6) {
            OperacionEstudiante operacion = estudiantes.deshacer();
            if (operacion == null) {
                System.out.println("No hay operaciones para deshacer.");
            } else if (operacion.getTipo() == OperacionEstudiante.Tipo.REGISTRO) {
                unidades.eliminarDependencia(operacion.getEstudiante().toString());
                System.out.println("Se deshizo el registro: " + operacion.getEstudiante().getMatricula());
            } else {
                agregarEstudianteAHierarquia(operacion.getEstudiante());
                System.out.println("Se recuperó el estudiante: " + operacion.getEstudiante().getMatricula());
            }
        }
    }

    private void menuAtencion() {
        encabezado("ATENCIÓN E HISTORIAL");
        System.out.println("  [1] Registrar solicitud");
        System.out.println("  [2] Atender siguiente solicitud");
        System.out.println("  [3] Recuperar última operación");
        int opcion = leerEntero("Opción: ");
        if (opcion == 1) {
            atencion.registrarSolicitud(leerEntero("Matrícula: "), leerTexto("Detalle: "));
            System.out.println("Solicitud encolada.");
        } else if (opcion == 2) {
            mostrar(atencion.atenderSiguiente());
        } else if (opcion == 3) {
            mostrar(atencion.recuperarUltimaOperacion());
        }
    }

    private void menuUnidades() {
        encabezado("ORGANIZACIÓN ACADÉMICA");
        System.out.println("  [1] Registrar unidad en ABB");
        System.out.println("  [2] Buscar unidad en ABB");
        System.out.println("  [3] Eliminar unidad de ABB");
        System.out.println("  [4] Ver recorridos del ABB");
        System.out.println("  [5] Agregar jerarquía académica");
        System.out.println("  [6] Ver árbol general");
        int opcion = leerEntero("Opción: ");
        if (opcion == 1) {
            System.out.println(unidades.registrar(leerTexto("Código: "), leerTexto("Nombre: ")) ? "Registrada." : "El código ya existe.");
        } else if (opcion == 2) {
            mostrar(unidades.buscar(leerTexto("Código: ")));
        } else if (opcion == 3) {
            System.out.println(unidades.eliminar(leerTexto("Código: ")) ? "Eliminada." : "No encontrada.");
        } else if (opcion == 4) {
            System.out.println("Preorden:");
            mostrarLista(unidades.listarPreOrden());
            System.out.println("Inorden:");
            mostrarLista(unidades.listarEnOrden());
            System.out.println("Postorden:");
            mostrarLista(unidades.listarPostOrden());
        } else if (opcion == 5) {
            System.out.println(unidades.agregarDependencia(leerTexto("Padre: "), leerTexto("Hijo: ")) ? "Agregada." : "No se pudo agregar.");
        } else if (opcion == 6) {
            mostrarLista(unidades.mostrarOrganizacion());
        }
    }

    private void menuLaboratorios() {
        encabezado("RED DE LABORATORIOS");
        System.out.println("  [1] Agregar equipo");
        System.out.println("  [2] Conectar equipos");
        System.out.println("  [3] Desconectar equipos");
        System.out.println("  [4] Recorrido BFS");
        System.out.println("  [5] Recorrido DFS");
        System.out.println("  [6] Ver equipos no alcanzables");
        int opcion = leerEntero("Opción: ");
        if (opcion == 1) {
            System.out.println(red.agregarEquipo(leerTexto("Equipo: ")) ? "Equipo agregado." : "El equipo ya existe.");
        } else if (opcion == 2) {
            String origen = leerTexto("Origen: ");
            String destino = leerTexto("Destino: ");
            int peso = leerEntero("Peso de la conexión: ");
            System.out.println(red.conectarLaboratorios(origen, destino, peso) ? "Conexión agregada." : "No se pudo agregar la conexión.");
        } else if (opcion == 3) {
            System.out.println(red.desconectarLaboratorios(leerTexto("Origen: "), leerTexto("Destino: ")) ? "Conexión eliminada." : "Conexión no encontrada.");
        } else if (opcion == 4) {
            mostrarLista(red.recorridoBfs(leerTexto("Inicio: ")));
        } else if (opcion == 5) {
            mostrarLista(red.recorridoDfs(leerTexto("Inicio: ")));
        } else if (opcion == 6) {
            mostrarLista(red.equiposNoAlcanzables(leerTexto("Inicio: ")).stream().sorted().toList());
        }
    }

    private void menuRecomendaciones() {
        encabezado("RECOMENDACIONES");
        System.out.println("  [1] Registrar amistad");
        System.out.println("  [2] Ver recomendaciones");
        int opcion = leerEntero("Opción: ");
        if (opcion == 1) {
            System.out.println(red.registrarAmistad(leerTexto("Persona: "), leerTexto("Amistad: ")) ? "Amistad registrada." : "La amistad ya existe.");
        } else if (opcion == 2) {
            List<Recomendacion> resultado = red.recomendaciones(leerTexto("Persona: "));
            mostrarLista(resultado);
        }
    }

    private int leerEntero(String mensaje) {
        while (true) {
            try {
                return Integer.parseInt(leerTexto(mensaje));
            } catch (NumberFormatException error) {
                System.out.println("Ingrese un número entero.");
            }
        }
    }

    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return entrada.nextLine().trim();
    }

    private void mostrar(Object valor) {
        System.out.println();
        System.out.println(valor == null ? "  Sin resultados." : "  " + valor);
    }

    private void mostrarLista(List<?> valores) {
        System.out.println();
        if (valores.isEmpty()) {
            System.out.println("  Sin resultados.");
            return;
        }
        for (int i = 0; i < valores.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + valores.get(i));
        }
    }

    private void encabezado(String titulo) {
        System.out.println();
        linea();
        System.out.println("  " + titulo);
        linea();
    }

    private void linea() {
        System.out.println("========================================");
    }

    private void agregarEstudianteAHierarquia(Estudiante estudiante) {
        unidades.agregarDependencia("UTA", estudiante.getCarrera());
        unidades.agregarDependencia(estudiante.getCarrera(), estudiante.toString());
    }
}
