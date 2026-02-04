package strategy;

import agent.*;
import vues.Maze;

public interface AgentStrategy {
      AgentAction getAction (Agent agent , Maze maze);
} 
