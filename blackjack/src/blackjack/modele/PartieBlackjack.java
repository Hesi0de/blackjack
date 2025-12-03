package blackjack.modele;

import java.util.ArrayList;
import cartes.modele.Paquet;

public class PartieBlackjack {

    private Paquet deck;
    private ArrayList<Joueur> joueurs;
    private Banque banque;

    public PartieBlackjack(int nbJoueurs) {
        deck = Paquet.creationPaquet52();
        deck.melanger();

        joueurs = new ArrayList<>();

        for (int i = 1; i <= nbJoueurs; i++) {
            joueurs.add(new Joueur("Joueur " + i));
        }

        banque = new Banque();

        distribuerInitiale();
    }

    private void distribuerInitiale() {
        for (Joueur j : joueurs) {
            j.getMain().ajouter(deck.retirerCarte());
            j.getMain().ajouter(deck.retirerCarte());
        }

        banque.getMain().ajouter(deck.retirerCarte());
        banque.getMain().ajouter(deck.retirerCarte());
    }

    public void hit(Joueur j) {
        j.getMain().ajouter(deck.retirerCarte());
    }

    public void tourBanque() {
        while (banque.doitTirer()) {
            banque.getMain().ajouter(deck.retirerCarte());
        }
    }

    public Banque getBanque() {
        return banque;
    }

    public ArrayList<Joueur> getJoueurs() {
        return joueurs;
    }
}
