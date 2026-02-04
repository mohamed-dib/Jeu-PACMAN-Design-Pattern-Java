package agent.factory;
import agent.PositionAgent;
import agent.Agent;
import agent.Fantom;

public class FantomeFactory implements AgentFactory {
 
    public Agent createAgent(PositionAgent pos){
        return new Fantom(pos);
    }
    
}
    

