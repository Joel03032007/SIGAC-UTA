package app;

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
        System.out.println("\nSIGAC-UTA");
        System.out.println("1. Gestionar estudiantes");
        System.out.println("2. Atención e historial");
        System.out.println("3. Gestionar unidades académicas");
        System.out.println("4. Red de laboratorios");
        System.out.println("5. Recomendaciones");
        System.out.println("0. Salir");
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
        System.out.println("1. Registrar  2. Buscar secuencial  3. Buscar ABB  4. Actualizar  5. Eliminar  6. Listar");
        int opcion = leerEntero("Opción: ");
        if (opcion == 1) {
            int matricula = leerEntero("Matrícula: ");
            System.out.println(estudiantes.registrar(matricula, leerTexto("Nombre: "), leerTexto("Carrera: ")) ? "Registrado." : "La matrícula ya existe.");
        } else if (opcion == 2) {
            mostrar(estudiantes.buscarPorMatricula(leerEntero("Matrícula: ")));
        } else if (opcion == 3) {
            mostrar(estudiantes.buscarEnArbol(leerEntero("Matrícula: ")));
        } else if (opcion == 4) {
            int matricula = leerEntero("Matrícula: ");
            System.out.println(estudiantes.actualizar(matricula, leerTexto("Nombre: "), leerTexto("Carrera: ")) ? "Actualizado." : "No encontrado.");
        } else if (opcion == 5) {
            System.out.println(estudiantes.eliminar(leerEntero("Matrícula: ")) ? "Eliminado." : "No encontrado.");
        } else if (opcion == 6) {
            mostrarLista(estudiantes.listar());
        }
    }

    private void menuAtencion() {
        System.out.println("1. Nueva solicitud  2. Atender siguiente  3. Deshacer operación");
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
        System.out.println("1. Registrar ABB  2. Buscar ABB  3. Eliminar ABB  4. Recorridos ABB  5. Agregar jerarquía  6. Ver jerarquía");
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
        System.out.println("1. Conectar  2. Desconectar  3. BFS  4. DFS  5. No alcanzables");
        int opcion = leerEntero("Opción: ");
        if (opcion == 1) {
            System.out.println(red.conectarLaboratorios(leerTexto("Origen: "), leerTexto("Destino: ")) ? "Conectados." : "La conexión ya existe.");
        } else if (opcion == 2) {
            System.out.println(red.desconectarLaboratorios(leerTexto("Origen: "), leerTexto("Destino: ")) ? "Desconectados." : "Conexión no encontrada.");
        } else if (opcion == 3) {
            mostrarLista(red.recorridoBfs(leerTexto("Inicio: ")));
        } else if (opcion == 4) {
            mostrarLista(red.recorridoDfs(leerTexto("Inicio: ")));
        } else if (opcion == 5) {
            mostrarLista(red.equiposNoAlcanzables(leerTexto("Inicio: ")).stream().sorted().toList());
        }
    }

    private void menuRecomendaciones() {
        System.out.println("1. Registrar amistad  2. Recomendar");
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
        System.out.println(valor == null ? "Sin resultados." : valor);
    }

    private void mostrarLista(List<?> valores) {
        if (valores.isEmpty()) {
            System.out.println("Sin resultados.");
            return;
        }
        valores.forEach(System.out::println);
    }
}
