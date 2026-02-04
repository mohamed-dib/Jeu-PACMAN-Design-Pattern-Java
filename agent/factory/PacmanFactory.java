package agent.factory;
import agent.PositionAgent;
import agent.Agent;
import agent.Pacman;

public class PacmanFactory implements AgentFactory{
    public Agent createAgent(PositionAgent pos){
        return new Pacman(pos);
    }
    
}
