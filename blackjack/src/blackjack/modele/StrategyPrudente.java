package blackjack.modele;

public class StrategyPrudente implements InterfaceStrategy{
    
    @Override
    public boolean doitTiree(int valeurDesCarteEnMain, Joueur joueur){
        if(valeurDesCarteEnMain < 13){
            return true;
        }
        return false;
    }

}
