package pe.utp.micromouse.student;

import pe.utp.micromouse.model.Direction;
import pe.utp.micromouse.model.Maze;
import pe.utp.micromouse.model.Position;
import pe.utp.micromouse.solver.MoveDecision;
import pe.utp.micromouse.solver.MoveResult;
import pe.utp.micromouse.solver.MouseSolver;
import pe.utp.micromouse.solver.SolverContext;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/**
 * STUB 4. Selección óptima. Proponga una estrategia que minimice pasos.
 * Compare su resultado con la referencia BFS mostrada por la interfaz.
 */
public class StudentOptimalSolver implements MouseSolver {

    private List<Direction> optimalPath = new ArrayList<>();
    private int pathIndex = 0;

    @Override 
    public String getName() { 
        return "Selección óptima del estudiante"; 
    }

    @Override 
    public void reset() { 
        optimalPath.clear();
        pathIndex = 0;
    }

    @Override
    public MoveDecision nextMove(SolverContext context) {
        if (context.isMapVisible() && optimalPath.isEmpty()) {
            calculateBfsPath(context);
        }

        if (pathIndex < optimalPath.size()) {
            Direction nextDir = optimalPath.get(pathIndex++);
            return MoveDecision.move(nextDir, "Siguiendo ruta óptima paso " + pathIndex);
        }

        for (Direction dir : context.getLegalMoves()) {
            Position nextPosition = context.getCurrentPosition().move(dir);
            if (!context.hasVisited(nextPosition)) {
                return MoveDecision.move(dir, "Modo sensores: explorando óptimo local");
            }
        }

        if (!context.getLegalMoves().isEmpty()) {
            Direction fallbackDir = context.getLegalMoves().get(0);
            return MoveDecision.move(fallbackDir, "Modo sensores: retrocediendo");
        }

        return MoveDecision.stop("Meta inalcanzable o fin de ruta");
    }

    private void calculateBfsPath(SolverContext context) {
        Maze maze = context.getMaze();
        if (maze == null) return;

        Position start = context.getCurrentPosition();
        Position goal = context.getGoalPosition();
        
        Queue<Position> queue = new ArrayDeque<>();
        Set<Position> visited = new HashSet<>();
        Map<Position, Position> parentMap = new HashMap<>();

        queue.offer(start);
        visited.add(start);
        boolean found = false;

        while (!queue.isEmpty()) {
            Position current = queue.poll();

            if (current.equals(goal)) {
                found = true;
                break;
            }

            for (Direction dir : Direction.values()) {
                Position next = current.move(dir);
                
                if (maze.isOpen(next) && !visited.contains(next)) {
                    visited.add(next);
                    parentMap.put(next, current);
                    queue.offer(next);
                }
            }
        }

        if (found) {
            List<Direction> reversePath = new ArrayList<>();
            Position current = goal;

            while (!current.equals(start)) {
                Position parent = parentMap.get(current);
                if (parent == null) break;
                
                reversePath.add(parent.directionTo(current));
                current = parent;
            }

            Collections.reverse(reversePath);
            this.optimalPath = reversePath;
            this.pathIndex = 0;
        }
    }

    @Override 
    public void onMoveResult(MoveResult result) { 
        if (!result.isValid()) {
            optimalPath.clear();
            pathIndex = 0;
        }
    }
}