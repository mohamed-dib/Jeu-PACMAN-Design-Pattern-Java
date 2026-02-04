package strategy;

import java.util.ArrayList;
import java.util.Random;

import agent.Agent;
import agent.AgentAction;
import vues.Maze;

public class StrategyRandomAction implements AgentStrategy{
     private int [] direcrion = {
                 AgentAction.NORTH,
                 AgentAction.SOUTH,
                 AgentAction.EAST,
                 AgentAction.WEST
              };

    private final Random random = new Random();

    public AgentAction getAction (Agent agent , Maze maze){
           ArrayList<AgentAction> listeActions = new ArrayList<AgentAction>();
            for (int d :direcrion){
                AgentAction action = new AgentAction(d);
                if (isLegalMove(action, agent,maze)){
                    listeActions.add(action);
                }
              }

              if (listeActions.isEmpty()){
                   return new AgentAction(AgentAction.STOP);
              }

              // retourner aleatoirement une action

              int randomint = random.nextInt(listeActions.size());
              return listeActions.get(randomint);
            }

     private boolean isLegalMove(AgentAction action , Agent agent , Maze maze){
            int nx = agent.getPosition().getX() + action.get_vx();
            int ny = agent.getPosition().getY() + action.get_vy();

           
              if (nx < 0 || nx >= maze.getSizeX() || ny < 0 || ny >= maze.getSizeY()) {
               return false;
             }

              
              return !maze.isWall(nx, ny);
        }



}
