package blackjack;

import blackjack.modele.Joueur;
import blackjack.modele.PartieBlackjack;

public class MainClass {
    public static void main(String[] args) {

        PartieBlackjack partie = new PartieBlackjack(1);

        Joueur joueur = partie.getJoueurs().get(0);

        System.out.println("Valeur joueur : " + joueur.getMain().getValeurMainTotale());
        System.out.println("Valeur banque : " + partie.getBanque().getMain().getValeurMainTotale());

        partie.hit(joueur);

        System.out.println("Après Hit -> Valeur joueur : " + joueur.getMain().getValeurMainTotale());

        partie.tourBanque();
        System.out.println("Fin banque -> " + partie.getBanque().getMain().getValeurMainTotale());
    }
}
