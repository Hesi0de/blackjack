package blackjack.modele.etat;

import blackjack.modele.PartieBlackjack;

public class EtatFinPartie extends EtatPartie {

    public EtatFinPartie(PartieBlackjack partie) {
        super(partie);
    }

    public void afficherResultat() {
        int scoreJoueur = partie.getJoueur().getMain().getValeurMainTotale();
        int scoreBanque = partie.getBanque().getMain().getValeurMainTotale();
        boolean joueurBust = partie.getJoueur().isLoose(); 
        boolean banqueBust = partie.getBanque().isLoose();

        System.out.println("\n--- RÉSULTATS ---");
        System.out.println("Joueur : " + scoreJoueur);
        System.out.println("Banque : " + scoreBanque);

        if (joueurBust) {
            System.out.println(">> PERDU ! Vous avez dépassé 21.");
        } else if (banqueBust) {
            System.out.println(">> GAGNÉ ! La banque a sauté.");
        } else if (scoreJoueur > scoreBanque) {
            System.out.println(">> GAGNÉ ! Votre score est meilleur.");
        } else if (scoreJoueur < scoreBanque) {
            System.out.println(">> PERDU ! La banque est meilleure.");
        } else {
            System.out.println(">> ÉGALITÉ (Push). Vous récupérez votre mise.");
        }
        
        System.out.println("-----------------");
        System.out.println("Relancez le programme pour rejouer.");
    }

}