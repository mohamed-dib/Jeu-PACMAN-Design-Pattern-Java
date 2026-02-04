package strategy;

import agent.Agent;
import agent.AgentAction;
import vues.Maze;

public class StraregyInteractifmode implements AgentStrategy {
     private int dir = AgentAction.STOP;

    public void setdirection ( int dir){
        this.dir = dir;
    }
          
    public AgentAction getAction (Agent agent , Maze maze){
        AgentAction action = new AgentAction(dir);

        if (!isLegalMove(action, agent, maze)) {
            return new AgentAction(AgentAction.STOP);
        }
        return action;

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

