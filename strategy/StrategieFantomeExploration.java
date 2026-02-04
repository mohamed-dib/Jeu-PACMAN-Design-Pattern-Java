package strategy;

import agent.Agent;
import agent.AgentAction;
import vues.Maze;
import java.util.*;

public class StrategieFantomeExploration implements AgentStrategy {

    private final int[] directions = {
        AgentAction.NORTH,
        AgentAction.SOUTH,
        AgentAction.EAST,
        AgentAction.WEST
    };

    private int derniereDirection = AgentAction.STOP;
    private Random generateurAleatoire = new Random();

    @Override
    public AgentAction getAction(Agent agent, Maze maze) {

        List<Integer> directionsValides = new ArrayList<>();

        for (int direction : directions) {

            // éviter demi-tour
            if (direction == directionOpposee(derniereDirection)) continue;

            AgentAction action = new AgentAction(direction);

            if (estDeplacementValide(action, agent, maze)) {
                directionsValides.add(direction);
            }
        }

        // si aucune direction (cul-de-sac)
        if (directionsValides.isEmpty()) {
            return mouvementAleatoireValide(agent, maze);
        }

        int directionChoisie =
            directionsValides.get(generateurAleatoire.nextInt(directionsValides.size()));

        derniereDirection = directionChoisie;
        return new AgentAction(directionChoisie);
    }


    private boolean estDeplacementValide(AgentAction action, Agent agent, Maze maze) {
        int nouvelleX = agent.getPosition().getX() + action.get_vx();
        int nouvelleY = agent.getPosition().getY() + action.get_vy();

        return nouvelleX >= 0 && nouvelleY >= 0
            && nouvelleX < maze.getSizeX()
            && nouvelleY < maze.getSizeY()
            && !maze.isWall(nouvelleX, nouvelleY);
    }

    private int directionOpposee(int direction) {
        switch (direction) {
            case AgentAction.NORTH: return AgentAction.SOUTH;
            case AgentAction.SOUTH: return AgentAction.NORTH;
            case AgentAction.EAST:  return AgentAction.WEST;
            case AgentAction.WEST:  return AgentAction.EAST;
            default: return AgentAction.STOP;
        }
    }

    private AgentAction mouvementAleatoireValide(Agent agent, Maze maze) {
        List<Integer> valides = new ArrayList<>();
        for (int direction : directions) {
            AgentAction action = new AgentAction(direction);
            if (estDeplacementValide(action, agent, maze)) {
                valides.add(direction);
            }
        }
        if (valides.isEmpty()) return new AgentAction(AgentAction.STOP);

        int choix = valides.get(generateurAleatoire.nextInt(valides.size()));
        derniereDirection = choix;
        return new AgentAction(choix);
    }
}
