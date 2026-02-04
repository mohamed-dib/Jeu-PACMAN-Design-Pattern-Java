package vues;

import javax.swing.*;
import java.awt.*;
import observateurDesign.Observateur;
import game.*;


public class ViewSimpleGame implements Observateur{
    public JLabel title2;
    public Game game;

    public ViewSimpleGame(Game game){
      this.game =game;
      this.game.enregistrerObservateur(this);
      this.vueSimpleGame();
    }
    
    public  void vueSimpleGame(){

      JFrame jFrame = new JFrame();
      jFrame.setTitle("Game");
      jFrame.setSize(new Dimension(700, 700));
      Dimension windowSize = jFrame.getSize();
      GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
      Point centerPoint = ge.getCenterPoint();
      int dx = centerPoint.x- windowSize.width / 2 ;
      int dy = centerPoint.y - windowSize.height / 2 - 350;
      jFrame.setLocation(dx, dy);
      jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    
      JPanel jpanel = new JPanel();
      this.title2=new JLabel("current turn");
      title2.setHorizontalAlignment(SwingConstants.CENTER);
      jpanel.add(title2);
      jFrame.add(jpanel);

      jFrame.setVisible(true);
    }

    public void actualiser(){
        this.title2.setText("current turn" + this.game.getTurn());
  
    }


}
