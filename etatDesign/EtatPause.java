package etatDesign;
import vues.*;

public class EtatPause implements GameEtat {
    public ViewCommand vue;

    public  EtatPause(ViewCommand vue){
        this.vue = vue;
    }

    public void gerer(){
        vue.btnRun.setEnabled(true);
        vue.btnStep.setEnabled(false);
        vue.btnPause.setEnabled(false);
        vue.btnRestart.setEnabled(true);
    }
     public String getDescriptionEtat(){
        return "Jeu en pause.";
     }
}




