package blackjack.modele;

public class StrategyAvance implements InterfaceStrategy{

    @Override
    public boolean doitTirer(int valeurDesCarteEnMain, Joueur joueur){
        if(valeurDesCarteEnMain >= 17){
            return false;
        }
        else if ((valeurDesCarteEnMain >= 14) && ( joueur.getMain().getNBCarte() == 2 )){
            return false;
        }
        return true;
    }
}
