package blackjack.vue;

import blackjack.controleur.ControleurBlackjack;
import cartes.modele.EcouteurModele;

public interface VueBlackjack extends EcouteurModele {
    double getMontantMise();

    void setControleur(ControleurBlackjack ctrl);

    void afficher(String messages);
    
    void fireChange();
}
