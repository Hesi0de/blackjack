package blackjack.modele;

import cartes.modele.Carte;

////// PATTERN ADAPTER //////

public class CarteBlackjack {
    private Carte carteAdaptee;

    public CarteBlackjack(Carte c) {
        this.carteAdaptee = c;
    }

    public int getPoints() {
        String v = carteAdaptee.getValeur();
        
        // Sécurité : On gère "Valet", "VALET", "valet"
        if (v.equalsIgnoreCase("VALET") || 
            v.equalsIgnoreCase("DAME") || 
            v.equalsIgnoreCase("ROI")) {
            return 10;
        }
        
        if (v.equalsIgnoreCase("AS")) {
            return 11;
        }
        
        try { 
            return Integer.parseInt(v); 
        } catch(Exception e) { 
            return 0; 
        }
    }

    public Carte getCarteOriginale() {
        return this.carteAdaptee;
    }

    @Override
    public String toString() { 
        return carteAdaptee.toString(); 
    }
}