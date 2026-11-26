# Matriz de pruebas

| Identificador | Clase | Caso | Resultado esperado |
|---|---|---|---|
| P-01 | PruebaEstudiantes | Comparar búsqueda de 30 | Se encuentra a Beto y se muestran comparaciones de vector y ABB |
| P-02 | PruebaEstudiantes | Registrar matrícula repetida | Se rechaza la matrícula 30 |
| P-02.1 | PruebaEstudiantes | Deshacer eliminación | Se recupera la matrícula 70 |
| P-03 | PruebaAtencion | Atender dos solicitudes | Se atiende primero la matrícula 50 |
| P-04 | PruebaAtencion | Recuperar última operación | Se obtiene la última acción registrada |
| P-05 | PruebaUnidades | Recorridos del ABB | Se imprimen preorden, inorden y postorden |
| P-06 | PruebaUnidades | Organización académica | Se muestra UTA, FISEI y sus carreras |
| P-07 | PruebaRed | BFS y DFS desde PC1 | Se recorren PC1, PC2 y PC3 por conexiones dirigidas con peso |
| P-08 | PruebaRed | Detectar equipos no alcanzables | Se reportan PC4, PC5 y PC6 |
| P-09 | PruebaRecomendaciones | Recomendar a Ana | Diego aparece antes que Elena por amigos en común |
| P-10 | PruebaCasoIntegrador | Ejecutar el caso obligatorio | Se cubren ABB, FIFO/LIFO, BFS, no alcanzables, recomendaciones y eliminación de arista |

## Ejecución

```powershell
javac -d out (Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName })
java -cp out pruebas.PruebaEstudiantes
java -cp out pruebas.PruebaAtencion
java -cp out pruebas.PruebaUnidades
java -cp out pruebas.PruebaRed
java -cp out pruebas.PruebaRecomendaciones
java -cp out pruebas.PruebaCasoIntegrador
```

Los resultados comprobados están en `docs/evidencias/resultados-verificados.md`.
