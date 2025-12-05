package blackjack.modele;

public class StrategyPrudente implements InterfaceStrategy{
    
    @Override
    public boolean doitTirer(int valeurDesCarteEnMain, Joueur joueur){
        if(valeurDesCarteEnMain < 13){
            return true;
        }
        return false;
    }

}
