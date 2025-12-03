package blackjack.modele;

public class MainJoueur {

    private cartes.modele.Paquet cartes;

    public MainJoueur() {
        cartes = new cartes.modele.Paquet();
    }

    public void ajouter(cartes.modele.Carte c) {
        cartes.ajouteCarte(c);
    }

    public cartes.modele.Paquet getCartes() {
        return cartes;
    }

    // Valeur totale de la main
    public int getValeur() {
        int total = 0;
        int nbAs = 0;

        for (cartes.modele.Carte c : cartes.getCartes()) {
            switch (c.getValeur()) {
                case "valet":
                case "dame":
                case "roi":
                    total += 10;
                    break;
                case "as":
                    nbAs++;
                    total += 11; // on compte l'as comme 11 au départ
                    break;
                default:
                    total += Integer.parseInt(c.getValeur());
            }
        }

        // Ajustement des As
        while (total > 21 && nbAs > 0) {
            total -= 10;
            nbAs--;
        }

        return total;
    }

    public boolean depasse() {
        return getValeur() > 21;
    }
}
