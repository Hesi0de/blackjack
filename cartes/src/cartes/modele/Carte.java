
package cartes.modele;


public class Carte {
   
    private String couleur;
    private String valeur;
    
    public Carte(String valeur, String couleur){
        this.valeur = valeur;
        this.couleur = couleur;
    }
    
    @Override
    public String toString(){
        return valeur + " de "+ couleur;
    }

    public String getCouleur() {
        return couleur;
    }

    public String getValeur() {
        return valeur;
    }
    
    @Override
    public boolean equals(Object obj) {
        if(this == obj){
            return true;
        }
        if (!(obj instanceof Carte)){
     return false;
    }
        Carte autre = (Carte) obj;
        return this.couleur.equals(autre.couleur) && this.valeur.equals(autre.valeur);
    }

    @Override
    public int hashCode() {
        return (couleur + valeur).hashCode();
    }

  
}
