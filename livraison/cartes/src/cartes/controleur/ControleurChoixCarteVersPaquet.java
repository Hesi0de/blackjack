package cartes.controleur;

import java.awt.event.*;
import cartes.vue.VuePaquetVisible;
import cartes.modele.Paquet;
import cartes.modele.Carte;

public class ControleurChoixCarteVersPaquet extends MouseAdapter{

    private VuePaquetVisible vue;
    private Paquet p;

    public ControleurChoixCarteVersPaquet(VuePaquetVisible vue, Paquet p) {
        this.vue = vue;
        this.p = p;


        vue.addMouseListener(this);
    }



    @Override
    public void mouseClicked(MouseEvent e){
        int x = e.getX();
        int largeur = 60 + 10;

        int index = (x - 10) / largeur;

        Paquet source = vue.getPaquet();
        if (index < 0 || index >= source.taille()){
            return;
        }

        Carte c = source.retirerUneCarte(index);
        if (c != null) {
            p.ajouteCarte(c);
            vue.repaint();
        }
    }

}
