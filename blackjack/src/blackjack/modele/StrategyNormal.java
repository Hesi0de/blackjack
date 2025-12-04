package blackjack.modele;

public class StrategyNormal implements InterfaceStrategy{
    
    @Override
    public boolean doitTirer(int valeurDesCarteEnMain, Joueur joueur){
        if(valeurDesCarteEnMain < 17){
            return true;
        }
        return false;
    }

}
