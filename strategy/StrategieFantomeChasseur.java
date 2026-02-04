package strategy;

import agent.Agent;
import agent.AgentAction;
import agent.PositionAgent;
import vues.Maze;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class StrategieFantomeChasseur implements AgentStrategy {

    private final int[] directions = {
        AgentAction.NORTH,
        AgentAction.SOUTH,
        AgentAction.EAST,
        AgentAction.WEST
    };
    private ArrayList<PositionAgent> pospacman = new ArrayList<PositionAgent>(); //pour recypere les position de pacman
    private int derniereDirection = AgentAction.STOP;
    private Random aleatoire = new Random();

    @Override
    public AgentAction getAction(Agent agent, Maze maze) {

        PositionAgent pacman = pacmanLePlusProche(agent, maze);
        if (pacman == null) {
            return new AgentAction(AgentAction.STOP);
        }

        int fantomeX = agent.getPosition().getX();
        int fantomeY = agent.getPosition().getY();

        int meilleureDistance = Integer.MAX_VALUE;
        List<Integer> meilleuresDirections = new ArrayList<>();

        for (int dir : directions) {

            // éviter demi-tour
            if (dir == directionOpposee(derniereDirection)) continue;

            AgentAction action = new AgentAction(dir);
            if (!estDeplacementValide(action, agent, maze)) continue;

            int nx = fantomeX + action.get_vx();
            int ny = fantomeY + action.get_vy();

            int distance = distanceManhattan(
                nx, ny,
                pacman.getX(), pacman.getY()
            );

            if (distance < meilleureDistance) {
                meilleureDistance = distance;
                meilleuresDirections.clear();
                meilleuresDirections.add(dir);
            } else if (distance == meilleureDistance) {
                meilleuresDirections.add(dir);
            }
        }

        // si aucune direction (cas rare)
        if (meilleuresDirections.isEmpty()) {
            return new AgentAction(AgentAction.STOP);
        }

        int directionChoisie =
            meilleuresDirections.get(aleatoire.nextInt(meilleuresDirections.size()));

        derniereDirection = directionChoisie;
        return new AgentAction(directionChoisie);
    }

   

    private boolean estDeplacementValide(AgentAction action, Agent agent, Maze maze) {
        int nx = agent.getPosition().getX() + action.get_vx();
        int ny = agent.getPosition().getY() + action.get_vy();

        return nx >= 0 && ny >= 0
            && nx < maze.getSizeX()
            && ny < maze.getSizeY()
            && !maze.isWall(nx, ny);
    }

    private int distanceManhattan(int x1, int y1, int x2, int y2) {
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }

    private int directionOpposee(int dir) {
        switch (dir) {
            case AgentAction.NORTH: return AgentAction.SOUTH;
            case AgentAction.SOUTH: return AgentAction.NORTH;
            case AgentAction.EAST:  return AgentAction.WEST;
            case AgentAction.WEST:  return AgentAction.EAST;
            default: return AgentAction.STOP;
        }
    }

    private PositionAgent pacmanLePlusProche(Agent agent, Maze maze) {
        List<PositionAgent> pacmans = pospacman;
        if (pacmans == null || pacmans.isEmpty()) return null;

        PositionAgent plusProche = null;
        int min = Integer.MAX_VALUE;

        for (PositionAgent p : pacmans) {
            int d = distanceManhattan(
                agent.getPosition().getX(),
                agent.getPosition().getY(),
                p.getX(), p.getY()
            );
            if (d < min) {
                min = d;
                plusProche = p;
            }
        }
        return plusProche;
    }

    public void setpospacman( ArrayList<PositionAgent> pospac){ //on pourra charger depuis pacmangame
        this.pospacman=pospac;
    }
}
