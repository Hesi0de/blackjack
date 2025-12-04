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

    // True si la main depasse 21 et donc que le joueur a perdu et false si la main est inferieur a 21
    public boolean isLoose(){
        return this.main.depasse();
    }

    public void recevoirCarte(CarteBlackjack c) {
        // On suppose que l'interface MainJoueur a une méthode "ajouter"
        this.main.ajouter(c); 
    }

}
