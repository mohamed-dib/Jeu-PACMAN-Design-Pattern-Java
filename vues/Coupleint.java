package vues;

public class Coupleint {
    //cette classe est juste pour definir un couple de int pour la methode meilleureDim de Pacmanvue
    private final int hauteur;
    private final int largeur;

    public Coupleint(int w , int h){
        this.hauteur=h;
        this.largeur=w;
    }

    public int getHauteur() {
        return hauteur;
    }

    public int getLargeur() {
        return largeur;
    }
    
}
