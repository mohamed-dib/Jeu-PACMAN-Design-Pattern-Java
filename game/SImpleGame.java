package game;

public class SImpleGame extends Game{
    
   public SImpleGame (int turn, int maxturn){
      super(turn, maxturn);
   }
   @Override
   public void takeTurn(){
    System.out.println("Tour : "+ getTurn()+ " du jeu en cours");
   }

   @Override
   public void initializeGame() {  
      System.out.println("Le jeu a commencé !!!! ");
    }

   @Override
   public boolean gameContintue() {
    return true;
      }

   @Override
   public void gameOver() {
    System.out.println("Partie finie");
    
   }

}
