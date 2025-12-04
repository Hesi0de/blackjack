package blackjack.modele.etat;

import blackjack.modele.PartieBlackjack;
import blackjack.modele.CarteBlackjack;
import cartes.modele.Carte;
import blackjack.modele.Banque;
import blackjack.modele.InterfaceStrategy;

public class EtatTourBanque extends EtatPartie {

    public EtatTourBanque(PartieBlackjack partie) {
        super(partie);
    }

    @Override
    public void terminerTour() {
        System.out.println("--- Tour de la Banque ---");
        
        Banque laBanque = (Banque) partie.getBanque();
        InterfaceStrategy strategie = laBanque.getStrategieBanque();
        
        
        int valeurMain = laBanque.getMain().getValeurMainTotale();
        
        while (strategie.doitTirer(valeurMain, laBanque)) {
            
            System.out.println("La banque décide de tirer...");
            
            Carte c = partie.piocher();
            CarteBlackjack cb = new CarteBlackjack(c);
            laBanque.getMain().ajouter(cb);
            
            valeurMain = laBanque.getMain().getValeurMainTotale();
            System.out.println("   -> Carte tirée : " + cb + " (Total: " + valeurMain + ")");
            
             if (laBanque.isLoose()) {
                 System.out.println("La banque a sauté !");
                 break; 
             }
        }

        System.out.println("La banque s'arrête.");
        partie.setEtat(new EtatFinPartie(partie));
    }
}