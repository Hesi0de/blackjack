package cartes.vue;

import javax.swing.*;
import java.awt.*;

import cartes.modele.EcouteurModele;
import cartes.modele.Paquet;

public abstract class VuePaquet extends JComponent implements EcouteurModele{

    private Paquet paquet;

    public VuePaquet(Paquet paquet){
        this.paquet = paquet;
        paquet.ajoutEcouteur(this);
    }

    public Paquet getPaquet(){
        return paquet;
    }

    public void paquetModifier(){
        repaint();
        revalidate();
    }


    @Override
    public void modeleMisAJour(Object source) {
        afficher();
    }
    
    public void afficher(){
        System.out.println("contenu du paquet");
        System.err.println(paquet);
    }   

    @Override
    protected abstract void paintComponent(Graphics gr);

}
