package cartes.controleur;

import cartes.modele.Paquet;

public class ControleurPaquet {
    private Paquet paquet;
    public ControleurPaquet(Paquet p) {
        this.paquet = p;
    }

    public void melanger() {
        paquet.melanger();
    }

    public void tirerCarte() {
        paquet.retirerCarte();
    }
}
