package pe.utp.micromouse.student;

import pe.utp.micromouse.model.Direction;
import pe.utp.micromouse.model.Position;
import pe.utp.micromouse.solver.MoveDecision;
import pe.utp.micromouse.solver.MoveResult;
import pe.utp.micromouse.solver.MouseSolver;
import pe.utp.micromouse.solver.SolverContext;

import java.util.Stack;

/**
 * STUB 3. Backtracking explícito.
 * Use una pila para recordar la ruta. Cuando no haya movimientos no visitados,
 * devuelva MoveDecision.backtrack(direccionInversa, "retroceso").
 */
public class StudentBacktrackingSolver implements MouseSolver {

    private final Stack<Direction> pathStack = new Stack<>();

    @Override 
    public String getName() { 
        return "Backtracking del estudiante"; 
    }

    @Override 
    public void reset() { 
        pathStack.clear();
    }

    @Override
    public MoveDecision nextMove(SolverContext context) {
        for (Direction dir : context.getLegalMoves()) {
            Position nextPosition = context.getCurrentPosition().move(dir);
            
            if (!context.hasVisited(nextPosition)) {
                pathStack.push(dir);
                return MoveDecision.move(dir, "Avanzando a celda no visitada");
            }
        }

        if (!pathStack.isEmpty()) {
            Direction lastMove = pathStack.pop();
            Direction oppositeDir = lastMove.opposite(); 
            
            return MoveDecision.backtrack(oppositeDir, "Retrocediendo (Backtracking)");
        }

        return MoveDecision.stop("No hay opciones y la pila está vacía");
    }

    @Override 
    public void onMoveResult(MoveResult result) { 
    }
}
