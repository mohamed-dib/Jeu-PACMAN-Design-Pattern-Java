package etatDesign;

import vues.*;

public class EtatPlay  implements GameEtat{
    public ViewCommand vue;

    public  EtatPlay(ViewCommand vue){
        this.vue = vue;
    }

    public void gerer(){
        vue.btnRun.setEnabled(false);
        vue.btnStep.setEnabled(false);
        vue.btnPause.setEnabled(true);
        vue.btnRestart.setEnabled(false);
    }

}
