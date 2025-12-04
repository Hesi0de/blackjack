package blackjack.modele;

import cartes.modele.Paquet;
import cartes.modele.Carte;

public class MainJoueurSecrete implements MainJoueur{

    private MainJoueurConcrete mainJ;

    public MainJoueurSecrete(MainJoueurConcrete mainJ){
        this.mainJ = mainJ;
    }

    //Délégation vers la Main concrete
    @Override
    public void ajouter(CarteBlackjack c) {
        this.mainJ.ajouter(c);
    }

    @Override
    public int getNBCarte(){
        return this.mainJ.getNBCarte();
    }
    
    @Override
    public Paquet getCartes() {
        throw new RuntimeException("getCartes est bloqué par le proxy pour éviter toute triche");
    }

    @Override
    public int getValeurMainTotale() {
        return this.mainJ.getValeurMainTotale();
    }

    @Override
    public boolean depasse() {
        return this.mainJ.depasse();
    }

}
