package game;
import java.util.ArrayList;

import vues.Maze;
import agent.*;
import agent.factory.*;
import strategy.*;


public class PacmanGame extends Game {
    
    private Maze labyrinthe ;
    public StrategyRandomAction randstrategy;
    private ArrayList<Agent> listeAgents;
    private int timer = 0;
    private boolean fontomscared = false;
    
    private String finraison = "";
    private AgentStrategy pacmanstrategy;
    private AgentStrategy fantomeStrat = new SrategyNoRetour();
   // private AgentStrategy fantomStrategy = new StrategyRandomAction(); // strategie aleatoire
    private int score = 0;
    
    

    public PacmanGame(int turn, int maxturn) {
        super(turn, maxturn);
    }
    
    public Maze getLabyrinthe() {
        return labyrinthe;
    }                                                                                       

    public ArrayList<Agent> getListeAgents() {
        return listeAgents;
    }
    
    public void setMaze(Maze maze){
        this.labyrinthe=maze;
        initializeGame();
    }
   
   
    public int getTimer() {
        return timer;
    }

    public int getscore(){
        return score;
    }

    public boolean isFontomscared() {
        return fontomscared;
    }

    
    public void setfantomscared(boolean b){
         fontomscared = b;
    }
    public void setTimer(int i){
        timer=i;
    }

    @Override
    public void initializeGame(){
        listeAgents = new ArrayList<Agent>();

        //ajouter les pacmans 
        ArrayList<PositionAgent> pacman_start = labyrinthe.getPacman_start();
        AgentFactory pacmanFactory = new PacmanFactory();
        for (PositionAgent p : pacman_start){
            listeAgents.add(pacmanFactory.createAgent(p));
        }
         
        //ajouter les fantomes
        ArrayList<PositionAgent> fantome_start = labyrinthe.getGhosts_start();
        AgentFactory fantomesFactory = new FantomeFactory();
        for (PositionAgent f : fantome_start){
            listeAgents.add(fantomesFactory.createAgent(f));
        }
        
    }

 

    @Override
    public void gameOver() {
      switch (finraison) {
        case "PACMANS_MORTS":
            System.out.println("\"Partie finie : tous les Pacmans sont morts.\"");
            break;
        case "AUCUNE_NOURRITURE":
            System.out.println("\"Partie finie : BRAVOOO , toutes les pastilles ont été mangées");
            break;
        default:
            System.out.println("Partie finie");
            break;
    }
    
    }

    public boolean isLegalMove(AgentAction action, Agent agent) {

        int nx = agent.getPosition().getX() + action.get_vx();
        int ny = agent.getPosition().getY() + action.get_vy();

        // limites
        if (nx < 0 || nx >= labyrinthe.getSizeX() || ny < 0 || ny >= labyrinthe.getSizeY()) {
           return false;
        }

        // mur
        return !labyrinthe.isWall(nx, ny);
}


    public void moveAgent(AgentAction action , Agent agent){
     if (isLegalMove(action, agent)){
        agent.getPosition().setX(agent.getPosition().getX()+action.get_vx());
        agent.getPosition().setY(agent.getPosition().getY()+action.get_vy());
        agent.getPosition().setDir(action.get_direction());
     }
     }
    

    public void eatpacgamme(Agent agent){
        if (agent instanceof Pacman){   
         
            PositionAgent pos = agent.getPosition();
            int x =pos.getX();
            int y = pos.getY();
            if (labyrinthe.isFood(x, y)){
                score+=10;// 10 point pour la nourriture
                notifierObservateur();
                labyrinthe.setFood(x,y, false);
                
            }
            if (labyrinthe.isCapsule(x, y)){
                setfantommanstrategy(new SrategyFuite());
                ((SrategyFuite)fantomeStrat).setpospacman(getPacmanPositions());//donner les position a la stratgie)
                score+=50; // 50 point pour les capsule 
                notifierObservateur();
                labyrinthe.setCapsule(x, y, false);
                setfantomscared(true);
                System.out.println("fantome apurées");
                timer = 20;
            }
        }

    }

    @Override
    public void takeTurn(){
       System.out.println("Tour : "+ getTurn()+ " du jeu en cours");
       if (!gameContintue()) return;
    
       for (Agent agent : this.listeAgents){

        if (!agent.isEnvie()) continue;
        
        AgentAction action;

        if (agent instanceof Pacman){
             action = pacmanstrategy.getAction(agent, labyrinthe);
        }else{
            if (fontomscared) { // si le fantome est apuré on met la strategy de fuite
                fantomeStrat = new SrategyFuite();
               ((SrategyFuite)fantomeStrat).setpospacman(getPacmanPositions());
               action = fantomeStrat.getAction(agent, labyrinthe);
            } else { // sinon la strategie d'attaque (niveau difficile)
               fantomeStrat = new StrategieFantomeChasseur();
               ((StrategieFantomeChasseur)fantomeStrat).setpospacman(getPacmanPositions());
                action = fantomeStrat.getAction(agent, labyrinthe);
            }
        } 
        moveAgent(action, agent);
        if (!agent.isEnvie()) continue;
        
       }

       Collisions();
       for (Agent agent : listeAgents) {
         if (agent instanceof Pacman && agent.isEnvie()) {
            eatpacgamme(agent);
         }
        }
       if (fontomscared) {
            timer --;
            if (timer<=0){
               setfantomscared(false);
                timer =0;
                setfantommanstrategy(new SrategyNoRetour());
                System.out.println("Fin de timer");
            }
        }
    }

    private void Collisions() {
      for (Agent pac : listeAgents) {
        if (!(pac instanceof Pacman)) continue;
        if(!pac.isEnvie())continue;

        int px = pac.getPosition().getX();
        int py = pac.getPosition().getY();

        for (Agent fantome : listeAgents) {
            if (!(fantome instanceof Fantom)) continue;
            if ( !fantome.isEnvie()) continue;

            int fx = fantome.getPosition().getX();
            int fy = fantome.getPosition().getY();

            if (px == fx && py == fy) {
               if (!fontomscared) { // fantôme normal

                 Pacman p = (Pacman) pac;
                 p.perdreVie();
                 notifierObservateur();
            
                if (p.getnbVie() > 0) {
                    // RESPAWN DU PACMAN
                    PositionAgent depart = labyrinthe.getPacman_start().get(0);
                    p.getPosition().setX(depart.getX());
                    p.getPosition().setY(depart.getY());
                }else {
                  // PACMAN DÉFINITIVEMENT MORT
                   p.setEnvie(false);
                   p.getPosition().setX(-1);
                   p.getPosition().setY(-1);
                  }

                  return; 
                }else{
                    score+=200; //200 point si on mange un fantome apurée
                    ((Fantom)fantome).setEnvie(false);
                    ((Fantom)fantome).getPosition().setX(-1);
                    ((Fantom)fantome).getPosition().setY(-1);
                    notifierObservateur();
                    return;
                }
            }
        }
     }
    }

   @Override
   public boolean gameContintue() {
      boolean pacmansenvie = false ;
       
      //verification des pacmans 
      for (Agent agent : listeAgents){
        if (agent instanceof Pacman && agent.isEnvie()) {
                     pacmansenvie = true; // cad il sont pas tous morts
            }
      }

      if (!pacmansenvie){
        this.finraison= "PACMANS_MORTS";
        setfinjeu(false);
        return false;
      }


      //on verifie les capsule et la nourriture si elles sont tous été consommées

       boolean resteamanger=false;
       for(int x=0; x<labyrinthe.getSizeX();x++){
        for(int y = 0; y<labyrinthe.getSizeY();y++){
               if (labyrinthe.isFood(x, y) || labyrinthe.isCapsule(x, y)){
                       resteamanger = true;
                       break; // cad y'en a encore a manger
               }
        }
        if (resteamanger) break; //sortie de la boucle
       }

       if(!resteamanger){
        this.finraison ="AUCUNE_NOURRITURE";
       setfinjeu(false);
        return false;
       }
      
    return true ; // si la paertie n'est pas finie

    }


   // on va recuperer les position des agent et fantome ;
   public ArrayList<PositionAgent> getPacmanPositions() {
     ArrayList<PositionAgent> positions = new ArrayList<>();
     if (listeAgents == null) return positions;
     for (Agent agent : listeAgents) {
        if (agent instanceof Pacman) {
            positions.add(agent.getPosition());
        }
     }
     return positions;
    }

    public ArrayList<PositionAgent> getfantomePositions() {
     ArrayList<PositionAgent> positions = new ArrayList<>();
     for (Agent agent : listeAgents) {
        if (agent instanceof Fantom  && agent.isEnvie()) {
            positions.add(agent.getPosition());
        }
     }
     return positions;
    }

    public void setpacmanstrategy(AgentStrategy strat){
        this.pacmanstrategy=strat;
    }

    public void setfantommanstrategy(AgentStrategy strat){
        this.fantomeStrat=strat;
    }

   
}