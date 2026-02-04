package controller;

import vues.*;
import game.*;
import etatDesign.*;

public  class ControllerSimpleGame extends AbstractController {
    
    public ViewCommand vueCommande;
    
    public ControllerSimpleGame(){
        super(new SImpleGame(0,10));
        vueCommande  = new ViewCommand(this.game,this);
        this.game.setEtat(new EtatInit(vueCommande));
        this.game.init();
    }


    @Override
     public void restart(){
       this.game.setEtat(new EtatInit(vueCommande));
       super.restart();
       
    }
    
    public void step(){
        if (game.getTurn()>=game.getMaxturn()){
            this.game.setEtat(new EtatFinal(vueCommande));
        }
          super.step();
    }
   
    @Override
    public void play(){
       this.game.setEtat(new EtatPlay(vueCommande));
       super.play();
       this.game.setEtat(new EtatFinal(vueCommande));

    }

    public void pause(){
        this.game.setEtat(new EtatPause(vueCommande));
        super.pause();
    }
    
}
