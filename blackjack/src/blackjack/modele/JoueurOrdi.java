package blackjack.modele;

public class JoueurOrdi extends Joueur {

    private InterfaceStrategy strat;

    public JoueurOrdi(InterfaceStrategy strat) {
        super("JoueurOrdi");
        this.strat = strat;
    }
    
    public void SetStrategieBanque(InterfaceStrategy stratBanque){
        this.strat = stratBanque;
    }

    public InterfaceStrategy getStrategieBanque(){
        return this.strat;
    }

}
