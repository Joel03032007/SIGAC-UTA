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

1. Gestión de estudiantes: lista enlazada, CRUD y búsqueda por matrícula.
2. Atención e historial: cola FIFO para solicitudes y pila LIFO para operaciones.
3. Organización académica: árbol binario de búsqueda de unidades.
4. Red de laboratorios: grafo dinámico y recorrido BFS.
5. Recomendaciones: contactos en común mediante el grafo.
6. Integración: menú único que conecta todos los módulos.

## Evidencia de pruebas

La matriz de pruebas está disponible en `docs/matriz-pruebas.md`.
