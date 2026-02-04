package strategy;


import java.util.ArrayList;
import java.util.Random;
import agent.Agent;
import agent.AgentAction;
import vues.Maze;

public class SrategyNoRetour implements AgentStrategy {
    
    //l'idee c'est de ne faire les aller retour pour rien (ex gauche droite gauche droite)
    private int [] direcrion = {
                 AgentAction.NORTH,
                 AgentAction.SOUTH,
                 AgentAction.EAST,
                 AgentAction.WEST
              };
    
    private final Random random = new Random();
    int dernieredir = AgentAction.STOP;
 
    public AgentAction getAction (Agent agent , Maze maze){
        ArrayList<AgentAction> continuer = new ArrayList<AgentAction>();
        ArrayList<AgentAction> autres = new ArrayList<AgentAction>();
        
        for (int d : direcrion){
                AgentAction action = new AgentAction(d);
                if (!isLegalMove(action, agent,maze))continue;
                if (d==opposite(dernieredir))continue;

                if (d == dernieredir){
                    continuer.add(new AgentAction(d));
                }else{
                    autres.add(new AgentAction(d));
                }
            }


            AgentAction choisi;

            if (!continuer.isEmpty()){
                choisi=continuer.get(0);
            } else if(!autres.isEmpty()){
                choisi=autres.get(random.nextInt(autres.size()));
            }else{
                AgentAction retour = new AgentAction(opposite(dernieredir));
                if (isLegalMove(retour, agent, maze)){
                    choisi = retour;
                }else{
                    return new AgentAction(AgentAction.STOP);
                }
            }
               
            dernieredir = choisi.get_direction();
       
            return choisi;
        
    }

    private boolean isLegalMove(AgentAction action , Agent agent , Maze maze){
            int nx = agent.getPosition().getX() + action.get_vx();
            int ny = agent.getPosition().getY() + action.get_vy();

            if (nx < 0 || nx >= maze.getSizeX() || ny < 0 || ny >= maze.getSizeY()) {
               return false;
            }
         
            return !maze.isWall(nx, ny);
        }


    public int opposite(int dir){
        switch (dir) {
            case AgentAction.NORTH:
                 return AgentAction.SOUTH;
            case AgentAction.SOUTH:
                 return AgentAction.NORTH;
            case AgentAction.EAST:
                 return AgentAction.WEST;
            case AgentAction.WEST:
                 return AgentAction.EAST;
            default :
                 return AgentAction.STOP;
        }

    } 
}
