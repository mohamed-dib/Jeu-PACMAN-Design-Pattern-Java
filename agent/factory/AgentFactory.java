package agent.factory;
import agent.PositionAgent;
import agent.Agent;

public interface AgentFactory {
    Agent createAgent(PositionAgent pos);
}