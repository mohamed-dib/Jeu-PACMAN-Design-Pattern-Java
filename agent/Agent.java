package agent;

public class Agent {

     private PositionAgent position;
     private boolean envie;


     public Agent (PositionAgent pos){
        this.position =pos;
     }
    

     public PositionAgent getPosition() {
         return position;
     }

     public void setPosition(PositionAgent position) {
         this.position = position;
     }


     public boolean isEnvie() {
         return envie;
     }


     public void setEnvie(boolean envie) {
         this.envie = envie;
     }


     
    
}