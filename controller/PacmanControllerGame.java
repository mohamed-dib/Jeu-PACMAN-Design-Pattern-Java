package controller;

import vues.Maze;
import vues.PacmanVue;
import vues.ViewCommand;
import javax.swing.JOptionPane;

import agent.AgentAction;
import etatDesign.EtatFinal;
import etatDesign.EtatInit;
import etatDesign.EtatPause;
import etatDesign.EtatPlay;
import game.PacmanGame;
import strategy.*;

public class PacmanControllerGame extends AbstractController {
    private PacmanVue pacmanVue;
    private ViewCommand vuCommand;
    private String pathmaze;
    private StraregyInteractifmode interactMode;


    public PacmanControllerGame(){
        
        super(new PacmanGame(0,2000));
         
        interactMode = new StraregyInteractifmode(); // crer la strategieinte
        ((PacmanGame)this.game).setpacmanstrategy(interactMode); //on donne pour le modele

        this.vuCommand = new ViewCommand(this.game, this);
        
        this.game.setEtat(new EtatInit(vuCommand));
       
        this.pacmanVue= new PacmanVue((PacmanGame)game,this);
       
    }

    public void initMaze(Maze maze,String path){
        this.pathmaze = path ; //sauvegarder en cas de restart
        PacmanGame pacmanGame = (PacmanGame) game;
        pacmanGame.setMaze(maze);
        game.init();
    }

    @Override
     public void restart(){
        try{
            Maze nouvMaze = new Maze(pathmaze);
            PacmanGame pacmanGame = (PacmanGame) game;
            pacmanGame.setMaze(nouvMaze);
            this.game.setEtat(new EtatInit(vuCommand));
            pacmanVue.updateMaze(nouvMaze);
            interactMode.setdirection(AgentAction.STOP);
            super.restart();       
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(vuCommand.commande, "Erreur en chargeant le labyrinthe : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }
       
    
    public void step(){
        if (game.getTurn()>=game.getMaxturn()){
            this.game.setEtat(new EtatFinal(vuCommand));
        }
          super.step();
    }
   
    @Override
    public void play(){
       this.game.setEtat(new EtatPlay(vuCommand));
       super.play();
       this.game.setEtat(new EtatFinal(vuCommand));

    }

    public void pause(){
        this.game.setEtat(new EtatPause(vuCommand));
        super.pause();
    }


    public void setdirection(int dir){
       if (interactMode != null) {        
            interactMode.setdirection(dir);
        }
    }
}
