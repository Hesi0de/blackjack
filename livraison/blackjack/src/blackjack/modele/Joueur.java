package blackjack.modele;

public class Joueur{

    private String nom;
    private MainJoueur main;
    private boolean aFini;

    public Joueur(String nom) {

        MainJoueurConcrete tmp = new MainJoueurConcrete();

        this.nom = nom;
        this.main = new MainJoueurSecrete(tmp);
        this.aFini = false;
    }

    /////// Fonctions utilitaires basiques ///////

    public String getNom() {
        return nom;
    }

    public MainJoueur getMain() {
        return this.main;
    }

    public boolean aFini() {
        return this.aFini;
    }

    public void finirTour() {
        this.aFini = true;
    }

    public boolean isLoose(){
        return this.main.depasse();
    }

    public void recevoirCarte(CarteBlackjack c) {
        this.main.ajouter(c); 
    }

}
