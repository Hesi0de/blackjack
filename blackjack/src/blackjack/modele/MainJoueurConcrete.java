package blackjack.modele;

import cartes.modele.Paquet;
import cartes.modele.Carte;

public class MainJoueurConcrete implements MainJoueur{

    private Paquet cartes;

    public MainJoueurConcrete() {
        cartes = new Paquet();
    }

    @Override
    public int getNBCarte(){
        return this.cartes.taille();
    }

    @Override
    public void ajouter(CarteBlackjack c) {
        cartes.ajouteCarte(c.getCarteOriginale());
    }

    @Override
    public Paquet getCartes() {
        return cartes;
    }

   @Override
    public int getValeurMainTotale() {
        int total = 0;
        int nombreAs = 0;

        for (Carte c : cartes.getCartes()) {
            
            // ASTUCE DU PATTERN ADAPTER :
            // On "habille" temporairement la carte générique en CarteBlackjack
            // juste pour lui demander sa valeur en points !
            CarteBlackjack adaptee = new CarteBlackjack(c);
            int val = adaptee.getPoints();
            total += val;
            
            if (val == 11) {
                nombreAs++;
            }
        }

        // Gestion intelligente des As :
        // Tant qu'on saute (bust) et qu'il nous reste des As comptés comme 11,
        // on les transforme en 1 (on retire 10 du total).
        while (total > 21 && nombreAs > 0) {
            total -= 10;
            nombreAs--;
        }

        return total;
    }
    @Override
    public boolean depasse() {
        return getValeurMainTotale() > 21;
    }
}