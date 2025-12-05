// blackjack/src/blackjack/MainClass.java
package blackjack;

import blackjack.modele.PartieBlackjack;
import blackjack.controleur.ControleurBlackjack;
//import de jb

public class MainClass {
    public static void main(String[] args) {
        // 1. Création du Modèle (Moteur de jeu)
        PartieBlackjack modele = new PartieBlackjack();

        // 2. Création de la Vue (Interface graphique)
        // (Elle a besoin du modèle pour afficher les cartes via Observer, souvent)
        //VueBlackjackGraphique vue = new VueBlackjackGraphique(modele);

        // 3. Création du Contrôleur (Le lien entre les deux)
        //ControleurBlackjack controleur = new ControleurBlackjack(modele, vue);

        // 4. Lancement
        //vue.afficher();
    }
}