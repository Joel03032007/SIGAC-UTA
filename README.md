# SIGAC-UTA

Sistema Inteligente de Gestión Académica y Conectividad para la Universidad Técnica de Ambato. Es un prototipo en Java por consola que aplica vectores, listas enlazadas, pilas, colas, árboles y grafos implementados dentro del proyecto.

## Requisitos

- Java 17 o superior
- PowerShell o una terminal compatible
- Git para revisar el historial del proyecto

## Compilación y ejecución

Desde la raíz del proyecto:

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName })
java -cp out app.Main
```

Para ejecutar las pruebas:

```powershell
java -cp out pruebas.PruebaEstudiantes
java -cp out pruebas.PruebaAtencion
java -cp out pruebas.PruebaUnidades
java -cp out pruebas.PruebaRed
java -cp out pruebas.PruebaRecomendaciones
java -cp out pruebas.PruebaCasoIntegrador
```

## Estructura del proyecto

```text
SIGAC-UTA/
├── docs/
│   ├── evidencias/
│   │   ├── prueba-atencion.png
│   │   ├── prueba-casoIntegrado.png
│   │   ├── prueba-estudiantes.png
│   │   ├── prueba-recomendaciones.png
│   │   ├── prueba-red.png
│   │   ├── prueba-unidades.png
│   │   ├── README.md
│   │   └── resultados-verificados.md
│   ├── complejidad.md
│   ├── contribuciones.md
│   └── matriz-pruebas.md
├── src/
│   ├── app/
│   │   └── Main.java
│   ├── estructuras/
│   │   ├── ArbolBinarioBusqueda.java
│   │   ├── ArbolGeneral.java
│   │   ├── Cola.java
│   │   ├── Grafo.java
│   │   ├── ListaEnlazada.java
│   │   ├── Pila.java
│   │   └── VectorEstudiantes.java
│   ├── modelo/
│   │   ├── Estudiante.java
│   │   ├── OperacionEstudiante.java
│   │   ├── Recomendacion.java
│   │   ├── SolicitudAtencion.java
│   │   └── UnidadAcademica.java
│   ├── pruebas/
│   │   ├── FormatoPrueba.java
│   │   ├── PruebaAtencion.java
│   │   ├── PruebaCasoIntegrador.java
│   │   ├── PruebaEstudiantes.java
│   │   ├── PruebaRecomendaciones.java
│   │   ├── PruebaRed.java
│   │   └── PruebaUnidades.java
│   └── servicios/
│       ├── ServicioAtencion.java
│       ├── ServicioEstudiantes.java
│       ├── ServicioRed.java
│       └── ServicioUnidades.java
├── .gitignore
└── README.md
```

## Módulos implementados

### M1. Gestión de estudiantes

- Registro, actualización, eliminación y listado de estudiantes.
- Control de matrículas repetidas.
- Vector y lista enlazada para almacenar estudiantes.
- ABB como índice por matrícula.
- Comparación visible entre búsqueda secuencial y búsqueda en ABB.
- Pila para deshacer la última alta o baja de estudiante.

### M2. Atención e historial

- Cola FIFO para registrar solicitudes de atención.
- Atención de solicitudes según el orden de llegada.
- Pila LIFO para recuperar la última acción registrada en el historial.

### M3. Organización académica

- Árbol general con raíz `UTA` para formar dependencias académicas.
- Al registrar un estudiante desde el menú, se agrega bajo su carrera.
- ABB de unidades académicas con inserción, búsqueda, eliminación y recorridos preorden, inorden y postorden.

### M4. Red de laboratorios

- Grafo dirigido con conexiones ponderadas.
- Registro de equipos y conexiones entre ellos.
- Recorridos BFS y DFS.
- Eliminación de conexiones y detección de equipos no alcanzables.

### M5. Recomendaciones

- Grafo no dirigido para representar amistades.
- Recomendaciones de segundo grado.
- Se excluye a la persona consultada y a sus amistades directas.
- Resultados ordenados por cantidad de amigos en común.

### M6. Integración y pruebas

- Menú único en consola en `src/app/Main.java`.
- Validación de opciones numéricas en el menú.
- Pruebas separadas por módulo y caso integrador.

## Caso integrador

La prueba `PruebaCasoIntegrador` utiliza las matrículas 50, 30, 70, 20, 40, 60 y 80 para comprobar el recorrido inorden y la eliminación en el ABB.

También verifica solicitudes FIFO, una operación LIFO, el recorrido BFS desde PC1, los equipos no alcanzables, las recomendaciones para Ana y la eliminación de una conexión de laboratorio.

Ejecutar:

```powershell
java -cp out pruebas.PruebaCasoIntegrador
```

## Decisiones de diseño

- La red de laboratorios es dirigida y cada conexión tiene un peso positivo.
- La red social es no dirigida porque una amistad es mutua.
- Los vecinos se recorren en el orden en que se registran las conexiones.
- La eliminación del ABB usa el sucesor inorden cuando el nodo tiene dos hijos.

## Documentación y evidencias

| Archivo o carpeta | Contenido |
|---|---|
| `docs/matriz-pruebas.md` | Casos de prueba y resultados esperados |
| `docs/complejidad.md` | Complejidad de operaciones principales |
| `docs/contribuciones.md` | Información de contribuciones |
| `docs/evidencias/` | Capturas de las ejecuciones |

### Capturas de pruebas

#### Gestión de estudiantes

<img src="docs/evidencias/prueba-estudiantes.png" alt="Prueba de estudiantes" width="700">

#### Atención e historial

<img src="docs/evidencias/prueba-atencion.png" alt="Prueba de atención" width="700">

#### Organización académica

<img src="docs/evidencias/prueba-unidades.png" alt="Prueba de unidades académicas" width="700">

#### Red de laboratorios

<img src="docs/evidencias/prueba-red.png" alt="Prueba de red de laboratorios" width="700">

#### Recomendaciones

<img src="docs/evidencias/prueba-recomendaciones.png" alt="Prueba de recomendaciones" width="700">

#### Caso integrador

<img src="docs/evidencias/prueba-casoIntegrado.png" alt="Prueba del caso integrador" width="700">

## Trabajo colaborativo

Los cambios del proyecto se registran mediante commits en Git. El historial puede revisarse con:

```powershell
git log --oneline
```

Universidad Técnica de Ambato · Estructura de Datos
