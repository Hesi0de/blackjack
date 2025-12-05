package blackjack.controleur;

import blackjack.modele.PartieBlackjack;
import blackjack.vue.VueBlackjack;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ControleurBlackjack {
    
    private PartieBlackjack modele;
    private VueBlackjack vue;

    public ControleurBlackjack(PartieBlackjack modele, VueBlackjack vue) {
        this.modele = modele;
        this.vue = vue;
        
        // On donne le contrôleur à la vue pour qu'elle puisse associer 
        // les boutons (Graphique) ou les commandes (Console)
        this.vue.setControleur(this);
    }

    // --- 1. Méthodes pour la VUE CONSOLE (Appel direct) ---
    
    public void demarrerPartie() {
        modele.lancerDistribution();
    }

    public void joueurVeutTirer() {
        try {
            modele.joueurTire();
            // Pas besoin de vue.fireChange(), le modèle le fait via Observer !
            verifierDefaite();
        } catch (IllegalStateException e) {
            vue.afficher("Action impossible : " + e.getMessage());
        }
    }

    public void joueurVeutRester() {
        try {
            modele.joueurReste();
            verifierResultatSiFini();
        } catch (IllegalStateException e) {
            vue.afficher("Action impossible : " + e.getMessage());
        }
    }

    // --- 2. Classes Internes pour la VUE GRAPHIQUE (Boutons Swing) ---
    
    public class EcouteurTirer implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            // On réutilise la méthode du dessus pour ne pas dupliquer le code
            joueurVeutTirer();
        }
    }

    public class EcouteurRester implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            joueurVeutRester();
        }
    }

    // --- 3. Méthodes privées utilitaires ---

    private void verifierDefaite() {
        // CORRECTION : isLoose est dans Joueur, pas dans PartieBlackjack
        if (modele.getJoueur().isLoose()) {
            vue.afficher("PERDU ! Vous avez dépassé 21.");
        }
    }
    
    private void verifierResultatSiFini() {
        // Cette partie est souvent gérée par l'EtatFinPartie du modèle qui affiche le résultat.
        // Mais si tu veux le forcer via le contrôleur pour une vue graphique, c'est ici.
        // Note : Dans ton pattern State, c'est l'EtatFinPartie qui fait le System.out.println.
        // Pour une vue graphique, il faudrait idéalement que l'Etat mette à jour une String dans le modèle.
        
        // Pour l'instant, on laisse le modèle gérer l'affichage console via les Etats.
    }
    
    // Cette méthode est utile si tu veux afficher le résultat dans une Popup graphique
    // Elle est optionnelle si ton EtatFinPartie fait déjà le travail en console.
    public void afficherResultatFinal(){
        int scoreJ = modele.getJoueur().getMain().getValeurMainTotale();
        // Attention : getBanque() ou getCroupier() selon ton nommage dans PartieBlackjack
        int scoreB = modele.getBanque().getMain().getValeurMainTotale();

        if (modele.getJoueur().isLoose()){
            vue.afficher("La banque gagne (vous avez dépassé 21)");
        } else if(modele.getBanque().isLoose()){
            vue.afficher("Vous avez gagné !! (La banque a sauté)");
        } else if (scoreJ > scoreB) {
            vue.afficher("VOUS GAGNEZ ! (" + scoreJ + " vs " + scoreB + ")");
        } else if (scoreJ < scoreB) {
            vue.afficher("La banque gagne. (" + scoreB + " vs " + scoreJ + ")");
        } else {
            vue.afficher("Égalité (Push).");
        }
    }
}