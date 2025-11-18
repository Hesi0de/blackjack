/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cartes.modele;

/**
 *
 * @author hervale211
 */
public class Carte {
    
    public final static String[] VALEURS52 = {"as","2","3","4","5","6","7","8","9","10","valet","dame","roi"};
    public final static String[] VALEURS32 = {"as","7","8","9","10","valet","dame","roi"};
    public final static String[] COULEURS = {"pique","trefle","carreau","coeur"};
 
    private String couleur;
    private String valeur;
    
    public Carte(String couleur, String valeur){
        this.valeur = valeur;
        this.couleur = couleur;
    }
    
    @Override
    public String toString(){
        return "("+this.couleur+" , "+this.valeur+")";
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
