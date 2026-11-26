# SIGAC-UTA

Sistema Inteligente de Gestión Académica y Conectividad para UTA, desarrollado en Java y ejecutado por consola.

## Requisitos

- Java 17 o superior

## Compilación y ejecución

Desde la raíz del proyecto:

```powershell
javac -d out (Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName })
java -cp out app.Main
```

## Estructura

```text
src/
  app/          Punto de entrada y menú de consola
  modelo/       Entidades del dominio
  estructuras/  Implementaciones de estructuras de datos
  servicios/    Operaciones de cada módulo
  pruebas/      Pruebas manuales por consola
docs/           Matriz de pruebas y contribuciones
```

## Módulos

1. Gestión de estudiantes: vector, lista enlazada, ABB, CRUD, control de duplicados y comparación visible de búsquedas.
2. Atención e historial: cola FIFO para solicitudes y pila LIFO para deshacer la última alta o baja de estudiante.
3. Organización académica: árbol general conectado con los estudiantes y ABB con recorridos preorden, inorden y postorden.
4. Red de laboratorios: grafo dinámico dirigido y ponderado, BFS, DFS, eliminación de conexiones y equipos no alcanzables.
5. Recomendaciones: contactos de segundo grado ordenados por amigos en común.
6. Integración: menú único, validaciones y pruebas separadas por módulo.

## Evidencia de pruebas

La matriz de pruebas está disponible en `docs/matriz-pruebas.md`, la complejidad temporal en `docs/complejidad.md` y las evidencias se guardan en `docs/evidencias/`.
