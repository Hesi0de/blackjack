package blackjack.modele;

import cartes.modele.Carte;
import cartes.modele.Paquet;

// --Pattern proxy-- 

public interface MainJoueur {
    
    public void ajouter(CarteBlackjack c);

    public Paquet getCartes();

    public int getNBCarte();

    public int getValeurMainTotale();

    public boolean depasse();

}
