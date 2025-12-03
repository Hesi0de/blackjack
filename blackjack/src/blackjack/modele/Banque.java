package blackjack.modele;

public class Banque extends Joueur {

    public Banque() {
        super("Banque");
    }

    public boolean doitTirer() {
        return getMain().getValeur() <= 17;
    }
    

}
