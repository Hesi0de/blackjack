package blackjack.modele.etat;

import blackjack.modele.Joueur;
import blackjack.modele.PartieBlackjack;
import blackjack.modele.joueur;
import cartes.modele.Carte;

public class EtatDistribution extends EtatPartie{
    public EtatDistribution (PartieBlackjack partie){
        super(partie);
    }
    @Override
    public void distribuerCarte(){
        System.out.println("distribution des cartes");
        partie.getJoueur().getMain();
        partie.getBanque().getMain();
        partie.getJoueur().getMain();
        partie.getBanque().getMain();
        partie.setEtat(new EtatJoueur(partie));
    }
    private void donnerCarte(Joueur j){
        Carte c = partie.piocher();
        
    }
}
