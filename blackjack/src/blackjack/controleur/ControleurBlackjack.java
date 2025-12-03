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
        this.vue.setControleur(this);
    }

    public class EcouteurMiser implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                double montant = vue.getMontantMise();
                vue.fireChange();
            } catch (NumberFormatException ex) {
                vue.afficher("Nombre pas valide");
            } catch (IllegalStateException | IllegalArgumentException ex) {
                vue.afficher(ex.getMessage());
            }
        }

    }

    public class EcouteurTirer implements ActionListener{
         @Override
        public void actionPerformed(ActionEvent e) {
            try {
                modele.joueurTire();
                vue.fireChange();
                if (modele.getJoueur().getMain().isLoose()) {
                    vue.afficher("Perdu ! Vous avez dépassé 21");
                }
            } catch (IllegalStateException ex) {
                vue.afficher("Impossible de tirer maintenant");
            }
        }
    }

    public class  EcouteurRester implements ActionListener {
        @Override
        public void actionPerformed (ActionEvent e){
            try{
                modele.joueurReste();
                vue.fireChange();
            }
            catch(IllegalStateException ex){
                vue.afficher("Impossible de stand pour le moment");
            }

        }
        
    }

    private void afficherResultatFinal(){
        int scoreJ = modele.getJoueur().getMain().getScore();
        int scoreB = modele.().getMain().getScore();

        if (scoreJ > 21){
            vue.afficher("La banque gagne (vous avez dépassé");
        } else if(scoreB > 21){
            vue.afficher("Vous avez gagnez !! (la banque à dépassé)");
        } else if (scoreJ > scoreB) {
            vue.afficher("VOUS GAGNEZ ! (" + scoreJ + " vs " + scoreB + ")");
        } else if (scoreJ < scoreB) {
            vue.afficher("La banque gagne. (" + scoreB + " vs " + scoreJ + ")");
        } else {
            vue.afficher("Égalité (Push).");
        }
    }

}