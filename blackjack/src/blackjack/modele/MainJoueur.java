package blackjack.modele;

import cartes.modele.Paquet;

public interface MainJoueur {
    
    public void ajouter(cartes.modele.Carte c);

    public Paquet getCartes();

    public int getValeurMainTotale();

    public boolean depasse();

}
