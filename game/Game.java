 package game;

 import java.util.ArrayList;
 import observateurDesign.*;
 import etatDesign.*;
 
 public abstract class Game implements java.lang.Runnable,Observable{
    private int turn;
    private int maxturn ;
    private boolean isRunning;
    private long time =170;
    private Thread thread ;
    private ArrayList<Observateur> observateurs;
    private GameEtat etat;
    private boolean finjeu = false;

    
    public Game(int turn, int maxturn) {
        this.turn = turn;
        this.maxturn = maxturn;
        this.observateurs = new ArrayList<Observateur>();
    }

    public abstract void initializeGame();
    public abstract void takeTurn();
    public abstract boolean gameContintue();
    public abstract void gameOver();

    public int getTurn() {
        return turn;
    }
    public int getMaxturn() {
        return maxturn;
    }
    public GameEtat getEtat(){
        return this.etat;
    }
    public boolean isRunning() {
        return isRunning;
    }
    public void settime(long time){
        this.time = time;
    }
    public boolean estfinjeu(){
        return finjeu;
    }
    public void init(){
        this.turn = 0;
        initializeGame();
        this.isRunning = true;
        if (etat != null) {
            etat.gerer();  
        }
        notifierObservateur();
    }

    public void step(){
        if (gameContintue() && (this.turn < this.maxturn)) {
           this.turn +=1;
           takeTurn(); 
           notifierObservateur();
        } else {
            isRunning= false;
            gameOver();
            if (etat != null) {
               etat.gerer();
            }

        }
    }

    public void pause(){
        etat.gerer();
        isRunning = false;
    }

    public void run(){
        while (isRunning) {
            step();
            try {
                Thread.sleep(time);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void launch(){
        if (etat != null) {
               etat.gerer();
        }
        isRunning = true;
        thread = new Thread(this);
        thread.start();

    }

    public void enregistrerObservateur(Observateur observateur){
        observateurs.add(observateur);
        }
	public void supprimerObservateur(Observateur observer){
        observateurs.remove(observer);
    }
	public void notifierObservateur(){
      javax.swing.SwingUtilities.invokeLater(() -> {
        for (int index = 0; index < observateurs.size(); index++){
        observateurs.get(index).actualiser();
    }
});
    }


    public void setEtat ( GameEtat etat){
        this.etat=etat;
    }

    public void setfinjeu(boolean b){
            finjeu = b;
    }
}
