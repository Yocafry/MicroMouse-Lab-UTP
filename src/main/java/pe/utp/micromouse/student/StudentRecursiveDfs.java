package pe.utp.micromouse.student;

import pe.utp.micromouse.model.Direction;
import pe.utp.micromouse.model.Position;
import pe.utp.micromouse.solver.MoveDecision;
import pe.utp.micromouse.solver.MoveResult;
import pe.utp.micromouse.solver.MouseSolver;
import pe.utp.micromouse.solver.SolverContext;

import java.util.HashSet;
import java.util.Set;
import java.util.Stack;

/**
 * STUB 2. Diseñe una exploración DFS recursiva.
 * Puede usar context.getMaze() en Mapa completo; en Solo sensores debe basarse en movimientos legales y memoria propia.
 */
public class StudentRecursiveDfs implements MouseSolver {

    private final Set<Position> globalVisited = new HashSet<>();
    private final Stack<Direction> recursionStack = new Stack<>();

    @Override 
    public String getName() { 
        return "DFS recursivo del estudiante"; 
    }

    @Override 
    public void reset() { 
        globalVisited.clear();
        recursionStack.clear();
    }

    @Override
    public MoveDecision nextMove(SolverContext context) {
        Position current = context.getCurrentPosition();
        globalVisited.add(current);

        for (Direction dir : context.getLegalMoves()) {
            Position nextPosition = current.move(dir);

            if (!globalVisited.contains(nextPosition) && !context.hasVisited(nextPosition)) {
                recursionStack.push(dir);
                return MoveDecision.move(dir, "DFS: Entrando a nivel recursivo");
            }
        }

        if (!recursionStack.isEmpty()) {
            Direction lastMove = recursionStack.pop();
            Direction returnDir = lastMove.opposite();
            return MoveDecision.backtrack(returnDir, "DFS: Retornando de la función (Regresar)");
        }

        return MoveDecision.stop("DFS terminado. No hay más rutas que explorar.");
    }

    @Override 
    public void onMoveResult(MoveResult result) { 
    }
}