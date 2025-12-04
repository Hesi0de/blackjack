package blackjack.modele;

import cartes.modele.Carte;

public class CarteBlackjack {
    private Carte carteAdaptee;

    public CarteBlackjack(Carte c) {
        this.carteAdaptee = c;
    }

    // J'ai renommé en getPoints() pour éviter la confusion avec getValeur() de la carte
    // Mais si tu préfères getValeur(), change-le aussi dans MainJoueurConcrete !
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