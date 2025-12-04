package blackjack.modele.etat;

import blackjack.modele.PartieBlackjack;

//////// PATTERN STATE ////////


public abstract class EtatPartie {
    protected PartieBlackjack partie;
    public EtatPartie (PartieBlackjack partie){
        this.partie =partie;
    }
    public void miser (double montant ){
        throw new IllegalStateException("Impossible de miser à ce moment de la partie");
    }

    public void distribuerCarte(){
        throw new IllegalStateException("Distribution impossible maintenant");
    }

    public void tirerCarte(){
        throw new IllegalStateException("Ce n'est pas le moment de tirer");
    }

    public void rester(){
        throw new IllegalStateException("Ce n'est pas le moment de rester");
    }

    public void terminerTour(){
        throw new IllegalStateException("Le tour ne peut être terminé mainteant");
    }
}
