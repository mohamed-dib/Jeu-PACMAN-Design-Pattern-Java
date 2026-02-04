package strategy;


import java.util.ArrayList;
import java.util.Random;
import agent.Agent;
import agent.PositionAgent;
import agent.AgentAction;
import vues.Maze;

public class SrategyFuite implements AgentStrategy {
    
    //l'idee c'est de ne faire les aller retour pour rien (ex gauche droite gauche droite)
    private int [] direcrion = {
                 AgentAction.NORTH,
                 AgentAction.SOUTH,
                 AgentAction.EAST,
                 AgentAction.WEST
              };
    private ArrayList<PositionAgent> pospacman = new ArrayList<PositionAgent>(); //pour recypere les position de pacman
    private final Random random = new Random();

    public AgentAction getAction (Agent agent , Maze maze){
        if (pospacman == null || pospacman.isEmpty()) {
            return new AgentAction(AgentAction.STOP);
    }
        int mindis = Integer.MAX_VALUE; // pour traiter la distance min
        PositionAgent pacproche = pospacman.get(0); //recuper le premier pac
        // on recupere les pos de agent ( fantome)
        int fx = agent.getPosition().getX();
        int fy = agent.getPosition().getY();
       
        // on trouve le pacman le plus proche parmis les pacmans
        for(PositionAgent p : pospacman){
                int d = Math.abs(p.getX()-fx)+Math.abs(p.getY()-fy);
                if (d<mindis){
                    mindis=d;
                    pacproche = p; //garder le pac le plus proche
                }
        }

        // choix de mouvement qui maximisela dis

        int px = pacproche.getX();
        int py = pacproche.getY();

        int bestdir=-1;
        ArrayList<AgentAction> listeActions = new ArrayList<AgentAction>();

        for (int d : direcrion){
            AgentAction action = new AgentAction(d);
            if (!isLegalMove(action, agent, maze))continue; // si il est pas legal passon a l'autre
            
            int prochainX = fx + action.get_vx();
            int prochainY = fy +action.get_vy();

            int dis = Math.abs(prochainX-px) + Math.abs(prochainY-py); //distance entre la fantome et le pac le plus proch

            if (dis > bestdir){
                bestdir = dis;
                listeActions.clear();
                listeActions.add(action);
            }else if(dis == bestdir){
                listeActions.add(action);
            }
        }

        

        return listeActions.get(random.nextInt(listeActions.size()));
    }

    private boolean isLegalMove(AgentAction action , Agent agent , Maze maze){
            int nx = agent.getPosition().getX() + action.get_vx();
            int ny = agent.getPosition().getY() + action.get_vy();

            if (nx < 0 || nx >= maze.getSizeX() || ny < 0 || ny >= maze.getSizeY()) {
               return false;
            }
         
            return !maze.isWall(nx, ny);
        }
    
    public void setpospacman( ArrayList<PositionAgent> pospac){ //on pourra charger depuis pacmangame
        this.pospacman=pospac;
    }
}
