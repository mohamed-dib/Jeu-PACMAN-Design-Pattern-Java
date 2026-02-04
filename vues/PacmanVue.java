package vues;

import java.io.File;
import java.util.ArrayList;
import javax.swing.*;

//pour les dimensions
//pareil
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import agent.AgentAction;
import agent.PositionAgent;
import controller.PacmanControllerGame;
import observateurDesign.Observateur;
import game.*;


public class PacmanVue implements Observateur {
     private PacmanControllerGame controller;
     private  PanelPacmanGame panel;
     private PacmanGame model;
     private JFrame frame ;
     private JLabel pntVie,nbVie;
       
     public PacmanVue(PacmanGame game , PacmanControllerGame conntroller){
          this.controller = conntroller;
          this.model = game;
          frame = new JFrame("Jeu Pacman"); 
          frame.setLayout(new BorderLayout());

          JPanel lingeinfo = new JPanel(new GridLayout(1,2));
          this.pntVie = new JLabel("point : 0 ");
          this.nbVie = new JLabel("Vies :");
          pntVie.setFont(pntVie.getFont().deriveFont(18f));
          nbVie.setFont(nbVie.getFont().deriveFont(18f));
          pntVie.setHorizontalAlignment(SwingConstants.CENTER);
          nbVie.setHorizontalAlignment(SwingConstants.CENTER);

          lingeinfo.add(pntVie);
          lingeinfo.add(nbVie);
          frame.add(lingeinfo,BorderLayout.NORTH);

          

          //gestion de la boite de diaogue
          File layoutsDir = new File(System.getProperty("user.dir"), "layouts");
          JFileChooser chooser = new JFileChooser(layoutsDir);
          chooser.setDialogTitle("Choisissez un fichier .lay");
          chooser.setAcceptAllFileFilterUsed(false);
          chooser.setFileSelectionMode(JFileChooser.FILES_ONLY);  
          int result = chooser.showOpenDialog(frame);

          if (result == JFileChooser.APPROVE_OPTION) {
               File selectedFile = chooser.getSelectedFile(); 
               try{
                  String absolutePath = selectedFile.getCanonicalPath();
                  Maze maze = new Maze(absolutePath);
                  this.panel = new PanelPacmanGame(maze);
                  frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
                  
                  frame.add(panel,BorderLayout.CENTER);   

                  //Amelioration de frame avant l'afichage
                  Coupleint couple = meilleureDim(maze);
                  frame.setSize(couple.getLargeur(),couple.getHauteur()); 
                  frame.setVisible(true);

                  model.enregistrerObservateur(this);
                  controller.initMaze(maze,absolutePath);

               } catch (Exception ex) {
                      ex.printStackTrace();
                     JOptionPane.showMessageDialog(frame, "Erreur en chargeant le labyrinthe : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
                }
          }else {
             
               System.out.println("Aucun fichier sélectionné.");
          }
          
          frame.addKeyListener(new KeyAdapter() {
             @Override
             public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                   case KeyEvent.VK_UP:
                     controller.setdirection(AgentAction.NORTH);
                     break;
                   case KeyEvent.VK_DOWN:
                     controller.setdirection(AgentAction.SOUTH);
                     break;
                   case KeyEvent.VK_LEFT:
                      controller.setdirection(AgentAction.WEST);
                      break;
                    case KeyEvent.VK_RIGHT:
                      controller.setdirection(AgentAction.EAST);
                     break;
                   }
              }
          });


     
     }

     public void update(){
       ArrayList<PositionAgent> pacmansPos = model.getPacmanPositions(); 
       ArrayList<PositionAgent> ghostsPos = model.getfantomePositions();
       
       if (pacmansPos != null && ghostsPos != null) {
            panel.setPacmans_pos(pacmansPos); 
            panel.setGhosts_pos(ghostsPos); 
            panel.repaint();
        }


     }

     public void updateMaze(Maze maze){
          this.panel.setMaze(maze);
     }

     public void actualiser(){
          this.pntVie.setText("point : " + model.getscore() );
          StringBuilder txtVie = new StringBuilder();

          for (agent.Agent a : model.getListeAgents()) {
            if (a instanceof agent.Pacman) {
              agent.Pacman p = (agent.Pacman) a;
              txtVie.append("Pacman : ").append(p.getnbVie()).append(" vies");
          }
         
       }

          nbVie.setText(txtVie.toString());
          update();      
     }

     public Coupleint meilleureDim(Maze maze){
           Dimension tailleecran = Toolkit.getDefaultToolkit().getScreenSize();
           //on prend 60 %  de l'ecran deja (ne pas prendre tt l'ecran)
           int hauteur = (int)(tailleecran.height * 0.6);
           int largeur = (int)(tailleecran.width*0.6);

           int mazeX = maze.getSizeX();
           int mazeY=maze.getSizeY();

           int taillecase = Math.min(
               largeur/mazeX, 
               hauteur/mazeY
           );

           return new Coupleint(mazeX*taillecase, mazeY*taillecase);



            

     }
}


