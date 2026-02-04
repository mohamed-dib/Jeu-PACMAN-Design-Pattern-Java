package etatDesign;
import vues.*;

public class EtatInit implements GameEtat {
    public ViewCommand vue;
    public  EtatInit(ViewCommand vue){
        this.vue = vue;
    }

    public void gerer(){
        vue.btnRestart.setEnabled(false);
        vue.btnPause.setEnabled(false);
        vue.btnRun.setEnabled(true);
        vue.btnStep.setEnabled(true);
}
}