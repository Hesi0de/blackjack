package blackjack.modele.etat;

import blackjack.modele.PartieBlackjack;
import blackjack.modele.CarteBlackjack;
import cartes.modele.Carte;

public class EtatJoueur extends EtatPartie {

    public EtatJoueur(PartieBlackjack partie) {
        super(partie);
    }

    @Override
    public void tirerCarte(){
        System.out.println("Le joueur Hit");
        
        Carte c = partie.piocher();
        CarteBlackjack cb = new CarteBlackjack(c);
        
        partie.getJoueur().getMain().ajouter(cb);
        
        if (partie.getJoueur().isLoose()) {
            System.out.println("Le joueur a perdu (Bust) !");
            partie.setEtat(new EtatFinPartie(partie));
        }
    }

    public void rester(){
        System.out.println("le joueur stand");

        partie.setEtat(new EtatTourBanque(partie));
        partie.getEtatPartie().terminerTour();
    }
    
}