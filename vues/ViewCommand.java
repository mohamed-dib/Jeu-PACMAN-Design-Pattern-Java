package vues;
import observateurDesign.*;
import controller.*;
import game.*;

import javax.swing.*;
import java.awt.*;                                                  

public class ViewCommand implements Observateur{
    private JLabel nbTurns;
    public JButton btnRestart,btnRun,btnStep,btnPause;
    public AbstractController controlleur;
    public JFrame commande;
    Game game;

    public ViewCommand(Game game, AbstractController controlleur){
      this.controlleur = controlleur;
      this.game=game;
      this.game.enregistrerObservateur(this);
      this.vueCommande();
    }
    public  void vueCommande (){
        commande = new JFrame();
        commande.setTitle("Game");
        commande.setSize(new Dimension(700, 700));
        Dimension windowSize = commande.getSize();
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        Point centerPoint = ge.getCenterPoint();
        int dx = centerPoint.x- windowSize.width / 2 ;
        int dy = centerPoint.y - windowSize.height / 2 - 350;
        commande.setLocation(dx, dy);
        commande.setSize(800,400);
        commande.setLayout(new GridLayout(2,1));


        JPanel LigneCommande = new JPanel(new GridLayout(1,4));
        this. btnRestart = new JButton(new ImageIcon("icons/icon_restart.png"));
        this.btnRun     = new JButton(new ImageIcon("icons/icon_run.png"));
        this.btnStep    = new JButton(new ImageIcon("icons/icon_step.png"));
        this.btnPause   = new JButton(new ImageIcon("icons/icon_pause.png"));



        btnRestart.addActionListener(e->controlleur.restart());
        btnRun.addActionListener(e->controlleur.play());
        btnStep.addActionListener(e->controlleur.step());
        btnPause.addActionListener(e->controlleur.pause());
        


        LigneCommande.add(btnRestart);
        LigneCommande.add(btnRun);
        LigneCommande.add(btnStep);
        LigneCommande.add(btnPause);
        commande.add(LigneCommande);

        JPanel blocpara = new JPanel(new GridLayout(1,2));
        JPanel parametre = new JPanel(new GridLayout(2,1,10,10));

        JLabel title2=new JLabel("Number of turns per second");
        title2.setHorizontalAlignment(SwingConstants.CENTER);

        JSlider slider = new JSlider(1,10,5);
        slider.setPaintTicks(true);     
        slider.setPaintLabels(true);    
        slider.setMajorTickSpacing(1);

        //listner poru le slider 
        slider.addChangeListener(e->{
          int vitesse = slider.getValue();
          controlleur.setspeed((double)vitesse);
        });

        parametre.add(title2);
        parametre.add(slider);   

        this.nbTurns = new JLabel("Turn: ");
        nbTurns.setHorizontalAlignment(SwingConstants.CENTER);
        nbTurns.setVerticalAlignment(SwingConstants.CENTER);
       
        blocpara.add(parametre);
        blocpara.add(nbTurns);
       
        commande.add(blocpara);
        commande.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        commande.setVisible(true);

    }
    public void actualiser(){
        this.nbTurns.setText("Turn : " + this.game.getTurn());
    }


    
}
