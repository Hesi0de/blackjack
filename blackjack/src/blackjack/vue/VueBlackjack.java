package blackjack.vue;

import blackjack.controleur.ControleurBlackjack;

public interface VueBlackjack {
    double getMontantMise();

    void setControleur(ControleurBlackjack ctrl);

    void afficher(String messages);
    
    void fireChange();
}
