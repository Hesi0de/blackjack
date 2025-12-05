package blackjack;

import blackjack.modele.CarteBlackjack;
import blackjack.modele.MainJoueurConcrete;
import cartes.modele.Carte;

public class TestScore {
    public static void main(String[] args) {
        System.out.println("--- DÉBUT DES TESTS UNITAIRES ---");

        // Cas 1 : Tête + As (Blackjack) -> Doit faire 21
        MainJoueurConcrete main1 = new MainJoueurConcrete();
        main1.ajouter(new CarteBlackjack(new Carte("Valet", "Coeur")));
        main1.ajouter(new CarteBlackjack(new Carte("As", "Pique")));
        assertScore(main1, 21, "Blackjack Naturel");

        // Cas 2 : As + As + 9 -> Doit faire 21 (11 + 1 + 9)
        // L'algo doit réduire un des As à 1
        MainJoueurConcrete main2 = new MainJoueurConcrete();
        main2.ajouter(new CarteBlackjack(new Carte("As", "Coeur")));
        main2.ajouter(new CarteBlackjack(new Carte("As", "Trefle")));
        main2.ajouter(new CarteBlackjack(new Carte("9", "Carreau")));
        assertScore(main2, 21, "Double As + 9");

        // Cas 3 : As + As + As -> Doit faire 13 ou 3 (selon la logique, ici 13 est mieux : 11+1+1)
        MainJoueurConcrete main3 = new MainJoueurConcrete();
        main3.ajouter(new CarteBlackjack(new Carte("As", "Coeur")));
        main3.ajouter(new CarteBlackjack(new Carte("As", "Trefle")));
        main3.ajouter(new CarteBlackjack(new Carte("As", "Pique")));
        assertScore(main3, 13, "Triple As"); // 11 + 1 + 1 = 13

        // Cas 4 : Tête + Tête + Tête -> 30 (Bust)
        MainJoueurConcrete main4 = new MainJoueurConcrete();
        main4.ajouter(new CarteBlackjack(new Carte("Roi", "Coeur")));
        main4.ajouter(new CarteBlackjack(new Carte("Dame", "Trefle")));
        main4.ajouter(new CarteBlackjack(new Carte("Valet", "Pique")));
        assertScore(main4, 30, "Trois Têtes (Bust)");
        
        System.out.println("--- FIN DES TESTS ---");
    }

    private static void assertScore(MainJoueurConcrete main, int attendu, String nomTest) {
        int calcul = main.getValeurMainTotale();
        if (calcul == attendu) {
            System.out.println("[OK] " + nomTest + " : " + calcul);
        } else {
            System.err.println("[ERREUR] " + nomTest + " : Attendu " + attendu + ", Reçu " + calcul);
        }
    }
}