# MicroMouse Lab UTP

Proyecto Maven educativo, sin dependencias externas, para practicar:

- recursividad y pila de llamadas;
- backtracking y algoritmos de vuelta atrás;
- selección óptima y comparación contra una referencia BFS;
- búsqueda, medición de tiempo, pasos y análisis experimental;
- Shell Sort y Quick Sort sobre resultados de benchmark, como extensión.

La interfaz está creada con **Swing y AWT**

---

## Requisitos

- JDK 11 o superior.
- NetBeans con soporte Maven, o Maven instalado en consola.

---

## Abrir en NetBeans

1. Descomprima el proyecto.
2. Abra NetBeans.
3. Seleccione `File > Open Project`.
4. Elija la carpeta que contiene `pom.xml`.
5. Ejecute `pe.utp.micromouse.app.MicroMouseApp`.

No agregue bibliotecas. El `pom.xml` no declara dependencias; solo configura la creación del JAR ejecutable.

También se incluye `dist/MicroMouseLabUTP.jar`, ya compilado con Java 11, para ejecución directa:

```bash
java -jar dist/MicroMouseLabUTP.jar
```

---

## Ejecutar por consola

```bash
mvn clean package
java -jar target/micromouse-lab-utp-1.0.0.jar
```

Para validar que los diez escenarios tienen una ruta hacia la meta:

```bash
mvn clean package
java -cp target/classes pe.utp.micromouse.app.QualityCheck
```

---

## Uso de la interfaz

1. Seleccione un escenario entre `S01` y `S10`.
2. Seleccione un algoritmo.
3. Seleccione el modo:
   - **Mapa completo**: el algoritmo puede consultar `context.getMaze()`.
   - **Solo sensores**: el algoritmo recibe sensores, movimientos legales, posición actual y memoria de visitados; `context.getMaze()` devuelve `null`.
4. Pulse **Iniciar** para animación automática o **Paso a paso** para una decisión por vez.
5. Pulse **Mostrar óptimo** para ver la ruta mínima calculada por BFS.
6. Revise los pasos, retrocesos, celdas exploradas, tiempo de decisión y evaluación.
7. Pulse **Comparar 10 escenarios** para generar una tabla experimental con el algoritmo seleccionado.

### Modo manual

Seleccione `Manual (flechas o botones)`. Use los botones o las flechas del teclado. El motor valida la pared y los límites.

---

## Escenarios

| ID | Escenario | Dificultad | Principal práctica |
|---|---|---|---|
| S01 | Camino recto | Muy simple | Movimiento y métricas |
| S02 | Un giro | Simple | Sensores y orientación |
| S03 | Callejón sin salida | Simple | Primer retroceso |
| S04 | Bifurcación | Media | Decisión entre ramas |
| S05 | Laberinto con bucle | Media | Estados visitados |
| S06 | Camino engañoso | Media | Backtracking completo |
| S07 | Corredores estrechos | Media-alta | Control de movimientos |
| S08 | Varias rutas | Alta | Comparación de rutas |
| S09 | Espiral y salidas falsas | Alta | Exploración profunda |
| S10 | Desafío final Micromouse | Difícil | Selección óptima |

Formato de los mapas:

```text
# = pared
. = camino libre
S = inicio
G = meta
```

Los mapas están en `src/main/resources/mazes/`.

---

## Algoritmos incluidos

| Algoritmo | Estado |
|---|---|
| Manual | Funcional |
| Aleatorio controlado | Funcional |
| Seguidor de pared derecha | Funcional |
| DFS recursivo con backtracking | Funcional |
| BFS de referencia | Funcional; se usa como ruta mínima |
| Stubs del estudiante | Preparados para completar |

La referencia BFS no es la ``respuesta'' para copiar. Su función es dar el menor número de pasos posible y permitir comparar la calidad de la estrategia implementada.

---

# Dónde modificar

Solo modifique archivos de:

```text
src/main/java/pe/utp/micromouse/student/
```

| Archivo | Objetivo |
|---|---|
| `StudentWallFollower.java` | Estrategia iterativa con sensores |
| `StudentRecursiveDfs.java` | DFS recursivo |
| `StudentBacktrackingSolver.java` | Backtracking con pila y retrocesos |
| `StudentOptimalSolver.java` | Estrategia de selección óptima |
| `StudentShellSortResults.java` | Ordenar resultados con Shell Sort |
| `StudentQuickSortResults.java` | Ordenar resultados con Quick Sort |

## No modificar

```text
engine/SimulationEngine.java
engine/ScoreEvaluator.java
engine/PathFinder.java
ui/MazePanel.java
ui/MainFrame.java
model/Maze.java
```

Estas clases son el motor, la interfaz y la referencia de evaluación.

---

# Contrato de los stubs

Todos los solvers implementan:

```java
public interface MouseSolver {
    String getName();
    void reset();
    MoveDecision nextMove(SolverContext context);
    void onMoveResult(MoveResult result);
}
```

## `reset()`

Se ejecuta al cargar o reiniciar el escenario.

Úselo para limpiar:

- conjunto de celdas visitadas;
- pila de la ruta;
- dirección actual;
- plan de movimientos;
- métricas internas del algoritmo.

## `nextMove(SolverContext context)`

Se ejecuta una vez por decisión. **No mueva el ratón directamente.** Solo devuelva una decisión. El motor se encarga de validar, actualizar la interfaz y contar métricas.

El objeto `context` entrega:

```java
Position getCurrentPosition();       // posición actual del ratón
Position getGoalPosition();          // posición meta
List<Direction> getLegalMoves();     // movimientos sin pared
SensorData getSensors();             // norte, este, sur y oeste abiertos/cerrados
Set<Position> getVisited();          // celdas exploradas por el motor
int getStepCount();                  // pasos realizados
boolean isMapVisible();              // modo activo
Maze getMaze();                      // mapa completo solo en Mapa completo; null en Solo sensores
```

Puede devolver:

```java
return MoveDecision.move(Direction.EAST, "Avanzo porque Este está libre");
return MoveDecision.backtrack(Direction.WEST, "No quedan opciones; retrocedo");
return MoveDecision.stop("No hay solución o falta completar el algoritmo");
```

## `onMoveResult(MoveResult result)`

Se ejecuta después de que el motor valida el movimiento.

Puede revisar:

```java
result.isValid();         // el movimiento fue válido
result.isBacktracking();  // fue un retroceso
result.isReachedGoal();   // llegó a G
result.getCurrent();      // nueva posición
```

---

# Ejemplo de implementación mínima

```java
@Override
public MoveDecision nextMove(SolverContext context) {
    for (Direction d : context.getLegalMoves()) {
        Position siguiente = context.getCurrentPosition().move(d);
        if (!context.hasVisited(siguiente)) {
            return MoveDecision.move(d, "Primera celda no visitada");
        }
    }
    return MoveDecision.stop("No hay opciones implementadas");
}
```

Ese ejemplo no es backtracking completo: solo muestra cómo devolver una decisión válida.

---

# Backtracking: guía para el estudiante

En `StudentBacktrackingSolver` se recomienda mantener:

```java
Stack<Position> ruta;
Set<Position> visitados;
```

Patrón esperado:

1. Desde la posición actual, revise movimientos legales.
2. Elija una celda no visitada.
3. Guarde la posición actual en la pila.
4. Avance a la nueva posición.
5. Si no quedan opciones, retire la posición actual de la pila.
6. Devuelva la dirección inversa mediante `MoveDecision.backtrack(...)`.

La interfaz pinta los retrocesos en rojo y los contabiliza.

---

# Evaluación automática

El motor calcula la ruta óptima mediante BFS y evalúa principalmente la cantidad de pasos:

\[
	ext{eficiencia} = rac{	ext{pasos óptimos}}{	ext{pasos realizados}} 	imes 100
\]

| Condición | Resultado |
|---|---|
| No alcanza `G` | FALLIDO |
| Igual a BFS | ÓPTIMO |
| Hasta 15% adicional | EXCELENTE |
| Hasta 40% adicional | BUENO |
| Hasta 100% adicional | ACEPTABLE |
| Más del doble de pasos | MEJORABLE |

El tiempo mostrado es el tiempo acumulado que tardó el algoritmo en decidir movimientos. Los pasos son la métrica principal porque no dependen del equipo.

---

# Actividades sugeridas

1. Resolver `S01` y `S02` manualmente; registrar pasos.
2. Comparar Aleatorio y Seguidor de pared en `S03` a `S05`.
3. Ejecutar DFS recursivo y observar la traza de retrocesos.
4. Implementar `StudentBacktrackingSolver`.
5. Comparar la solución con BFS en `S06` a `S10`.
6. Ejecutar benchmark completo y ordenar los resultados por pasos usando los stubs de Shell Sort o Quick Sort.

---

# Preguntas de análisis

1. ¿Por qué un algoritmo con menos celdas exploradas no siempre genera la ruta más corta?
2. ¿Qué diferencia existe entre DFS recursivo y BFS para llegar a la meta?
3. ¿Qué estructura de datos permite recordar por dónde volver durante backtracking?
4. ¿Qué pasa si no se registran celdas visitadas en un laberinto con ciclo?
5. ¿Por qué los pasos son una métrica más justa que los milisegundos al comparar equipos diferentes?
