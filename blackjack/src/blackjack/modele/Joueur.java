package blackjack.modele;

public class Joueur {

    private String nom;
    private MainJoueur main;
    private boolean aFini;

    public Joueur(String nom) {
        this.nom = nom;
        this.main = new MainJoueur();
        this.aFini = false;
    }

    public String getNom() {
        return nom;
    }

    public MainJoueur getMain() {
        return main;
    }

    public boolean aFini() {
        return aFini;
    }

    public void finirTour() {
        aFini = true;
    }
}
