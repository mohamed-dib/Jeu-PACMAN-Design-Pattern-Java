package etatDesign;

import vues.*;

public class EtatFinal implements GameEtat {
    public ViewCommand vue;

    public  EtatFinal(ViewCommand vue){
        this.vue = vue;
    }

    public void gerer(){
        vue.btnRun.setEnabled(false);
        vue.btnStep.setEnabled(false);
        vue.btnPause.setEnabled(false);
        vue.btnRestart.setEnabled(true);
    }
   
}
