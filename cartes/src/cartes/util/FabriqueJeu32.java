package cartes.util;

import cartes.modele.Carte;
import cartes.modele.Paquet;

public class FabriqueJeu32 extends FabriqueJeu {
    @Override
    public Paquet creerPaquet() {
        Paquet paquet = new Paquet();
        String[] couleurs = { "Coeur", "Carreau", "Pique", "Trèfle" };
        String[] valeurs = { "7", "8", "9", "10", "Valet", "Dame", "Roi", "As" };
        for (String c : couleurs) {
            for (String v : valeurs) {
                // 32 pas 52 mais pas besoin de faire 2 enums
                paquet.ajouteCarte(new Carte(v, c));
            }
        }
        return paquet;
    }
}
