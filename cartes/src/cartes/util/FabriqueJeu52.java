package cartes.util;

import cartes.modele.Carte;
import cartes.modele.Paquet;

public class FabriqueJeu52 extends FabriqueJeu{
    @Override
    public Paquet creerPaquet(){
        Paquet paquet = new Paquet();
         String[] couleurs = { "Coeur", "Carreau", "Pique", "Trèfle" };
        String[] valeurs = {"2","3","4","5","6", "7", "8", "9", "10", "Valet", "Dame", "Roi", "As" };
        for (String c : couleurs){
            for (String v : valeurs){
                paquet.ajouteCarte(new Carte(v, c));
            }
        } 
        return paquet;
    }
}
