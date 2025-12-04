package blackjack.modele;

/////// PATTERN STRATEGY ////

public interface InterfaceStrategy {

    public boolean doitTirer(int valeurDesCarteEnMain, Joueur joueur);
    
}
