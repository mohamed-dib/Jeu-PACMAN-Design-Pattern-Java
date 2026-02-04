package controller;

import game.*;


public abstract class AbstractController {
    public Game game ;

    public AbstractController(Game game){
        this.game=game;
    }
    public void restart(){
        game.pause();
        game.init();
    }
    
    public void step(){
        game.step();
    }

    public void play(){
        game.launch();
    }

    public void pause(){
        game.pause();
    }
    
    public void setspeed(double speed){
       long time = (long)(1000/speed);
       game.settime(time);
    }


    
}
