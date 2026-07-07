package pe.utp.micromouse.student;

import pe.utp.micromouse.model.Direction;
import pe.utp.micromouse.solver.MoveDecision;
import pe.utp.micromouse.solver.MoveResult;
import pe.utp.micromouse.solver.MouseSolver;
import pe.utp.micromouse.solver.SolverContext;

/**
 * STUB 1. Implemente una estrategia iterativa que use sensores y siga una pared.
 * Recibe sensores, movimientos legales, posición actual y meta mediante SolverContext.
 */
public class StudentWallFollower implements MouseSolver {

    private Direction currentHeading = Direction.NORTH;

    @Override 
    public String getName() { 
        return "Seguidor de pared del estudiante"; 
    }

    @Override 
    public void reset() { 
        currentHeading = Direction.NORTH;
    }

    @Override
    public MoveDecision nextMove(SolverContext context) {

        Direction right = getRightDirection(currentHeading);
        Direction ahead = currentHeading;
        Direction left = getLeftDirection(currentHeading);
        Direction back = currentHeading.opposite();

        if (context.getLegalMoves().contains(right)) {
            currentHeading = right;
            return MoveDecision.move(right, "Girando a la derecha siguiendo la pared");
        } 
        
        if (context.getLegalMoves().contains(ahead)) {
            return MoveDecision.move(ahead, "Avanzando de frente junto a la pared");
        } 
        
        if (context.getLegalMoves().contains(left)) {
            currentHeading = left;
            return MoveDecision.move(left, "Camino al frente bloqueado, girando a la izquierda");
        } 
        
        if (context.getLegalMoves().contains(back)) {
            currentHeading = back;
            return MoveDecision.move(back, "Callejón sin salida, dando la vuelta");
        }

        return MoveDecision.stop("Atrapado: No existen movimientos legales disponibles");
    }

    @Override 
    public void onMoveResult(MoveResult result) {
        if (!result.isValid()) {
            currentHeading = getLeftDirection(currentHeading);
        }
    }

    
    private Direction getRightDirection(Direction heading) {
        switch (heading) {
            case NORTH: return Direction.EAST;
            case EAST:  return Direction.SOUTH;
            case SOUTH: return Direction.WEST;
            case WEST:  return Direction.NORTH;
            default:    return heading;
        }
    }

    private Direction getLeftDirection(Direction heading) {
        switch (heading) {
            case NORTH: return Direction.WEST;
            case WEST:  return Direction.SOUTH;
            case SOUTH: return Direction.EAST;
            case EAST:  return Direction.NORTH;
            default:    return heading;
        }
    }
}