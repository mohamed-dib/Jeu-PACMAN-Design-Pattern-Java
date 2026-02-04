package agent;

public class Pacman extends Agent {
    
    int nbVie = 5;
    public Pacman(PositionAgent pos){
        super(pos);
        setEnvie(true);
    }
    public void perdreVie(){
        nbVie--;
    }
    public int getnbVie(){
        return nbVie;
    }
}
