package cartes.util;

import cartes.modele.Paquet;

public class FabriqueJeu {
    public static Paquet creerJeu(String type){
        switch (type.toLowerCase()) {
            case "52":
                return Paquet.creationPaquet52();
            case "32":
                return Paquet.creationPaquet32();        
            default:
                throw new IllegalArgumentException("Type de jeu incoonu" +type);
        }
    }
}
