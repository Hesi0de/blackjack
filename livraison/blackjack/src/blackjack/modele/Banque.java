package blackjack.modele;

public class Banque extends Joueur {

    private InterfaceStrategy strat;

    public Banque() {
        super("Banque");
        this.strat = new StrategyNormal();
    }
    
    public void SetStrategieBanque(InterfaceStrategy stratBanque){
        this.strat = stratBanque;
    }

    public InterfaceStrategy getStrategieBanque(){
        return this.strat;
    }

}
