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
    public void ajouter(Carte c) {
        cartes.ajouteCarte(c);
    }

    @Override
    public Paquet getCartes() {
        return cartes;
    }

    @Override
    public int getValeurMainTotale() {
        
        int total = 0;

        for (Carte c : cartes.getCartes()) {
            switch (c.getValeur()) {
                case "valet":
                    total += 10;
                    break;

                case "dame":
                    total += 10;
                    break;

                case "roi":
                    total += 10;
                    break;

                case "as":
                    if((total+11) > 21){
                        total += 1;
                    } else {
                        total += 11;
                    }
                    break;
                default:
                    total += Integer.parseInt(c.getValeur());
            }
        }
        return total;
    }

    @Override
    public boolean depasse() {
        return getValeurMainTotale() > 21;
    }
}