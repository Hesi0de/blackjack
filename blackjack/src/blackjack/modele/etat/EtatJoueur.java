package blackjack.modele.etat;

import blackjack.modele.PartieBlackjack;
import cartes.modele.Carte;

public class EtatJoueur extends EtatPartie {

    public EtatJoueur(PartieBlackjack partie) {
        super(partie);
    }

    @Override
    public void tirerCarte(){
        System.out.println("Le joueur tire une carte (Hit)");
        
        // 1. Piocher et Adapter
        Carte c = partie.piocher();
        
        partie.getJoueur().recevoirCarte(c);
        
        // 3. IMPORTANT : Vérifier si on a sauté (Bust)
        // On suppose que MainJoueur a une méthode estBust() ou getScore() > 21
        if (partie.getJoueur().getMain().estFini()) {
            System.out.println("BOOM ! Le joueur a dépassé 21.");
            // On passe directement en fin de partie (Perdant)
            // partie.setEtat(new EtatFinPartie(partie)); 
        }
    }

    @Override
    public void rester(){
        System.out.println("Le joueur s'arrête (Stand)");
        
        // 1. On passe la main au Croupier
        partie.setEtat(new EtatTourCroupier(partie));
        
        // 2. On déclenche l'IA du croupier immédiatement
        // On récupère le NOUVEL état et on lui dit "joue ton tour"
        partie.getEtatCourant().terminerTour(); 
    }   
}