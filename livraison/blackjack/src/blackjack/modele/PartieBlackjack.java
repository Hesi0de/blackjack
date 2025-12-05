package blackjack.modele;

import blackjack.modele.etat.*;
import cartes.modele.Paquet;
import cartes.modele.Carte;
import cartes.util.FabriqueJeu52;

public class PartieBlackjack {
    
    private EtatPartie etatCourant;
    private Paquet paquet;
    
    private Joueur joueur; 
    private Banque banque;
    
    public PartieBlackjack() {
        // Initialisation
        FabriqueJeu52 fabrique = new FabriqueJeu52();
        this.paquet = fabrique.creerPaquet();
        this.paquet.melanger();
        
        //déclarer joueur
        this.joueur = new Joueur("Joueur 1");
        this.banque = new Banque();

        // État initial :
        this.etatCourant = new EtatDistribution(this);
    }

    // --- Méthode de changement d'état (Pattern State) ---
    public void setEtat(EtatPartie nouvelEtat) {
        this.etatCourant = nouvelEtat;
        // Optionnel : Notifier la vue que l'état a changé (Observer Pattern)
        System.out.println(">>> Changement d'état : " + nouvelEtat.getClass().getSimpleName());
        //fireChange();
    }

    public EtatPartie getEtatPartie(){
        return etatCourant;
    }

    // --- Délégation des actions à l'état courant ---
    public void miser(double montant) {
        etatCourant.miser(montant);
    }

    public void lancerDistribution() {
        etatCourant.distribuerCarte();
    }

    public void joueurTire() {
        etatCourant.tirerCarte();
    }

    public void joueurReste() {
        etatCourant.rester();
    }
    public boolean isLoose(){
        return joueur.isLoose();
    }
    // --- Méthodes utilitaires pour les Etats ---
    public Carte piocher() {
        return paquet.piocher();
    }
    
    public Joueur getJoueur() { return joueur; }
    public Joueur getBanque() { return banque; }
}