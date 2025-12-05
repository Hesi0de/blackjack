package cartes.controleur;

import java.awt.event.*;
import cartes.vue.VuePaquet;
import cartes.modele.Paquet;
import cartes.modele.Carte;

public class ControleurPiocheVersPaquet extends MouseAdapter{

    private VuePaquet vue;
    private Paquet pp;

    public ControleurPiocheVersPaquet(VuePaquet vue, Paquet pp) {
        this.vue = vue;
        this.pp = pp;

        vue.addMouseListener(this);
    }

    @Override
    public void mouseClicked(MouseEvent e){
        Paquet p = vue.getPaquet();
        if(p.taille() == 0){
            return;
        }
        Carte c = p.retirerUneCarte(0);
        if(c != null){
            pp.ajouteCarte(c);
            vue.repaint();
        }

    }

}
