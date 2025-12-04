package blackjack.modele.etat;

import blackjack.modele.Joueur;
import blackjack.modele.PartieBlackjack;
import blackjack.modele.CarteBlackjack; // Ton Adapter
import cartes.modele.Carte;

public class EtatDistribution extends EtatPartie {

    public EtatDistribution (PartieBlackjack partie){
        super(partie);
    }

    @Override
    public void distribuerCarte(){
        System.out.println("--- Distribution ---");
        
        donnerCarte(partie.getJoueur());
        donnerCarte(partie.getBanque()); // Supposons que getBanque() renvoie le croupier
        donnerCarte(partie.getJoueur());
        donnerCarte(partie.getBanque());
        
        partie.setEtat(new EtatJoueur(partie));
    }

    private void donnerCarte(Joueur j){
        Carte c = partie.piocher();
        CarteBlackjack cb = new CarteBlackjack(c);
        
        // CORRECTION ICI : On récupère la main, PUIS on ajoute
        // (Il faut que l'interface MainJoueur ait la méthode 'ajouter')
        j.getMain().ajouter(cb); 
    }
}