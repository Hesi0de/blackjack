/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cartes.modele;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/**
 *
 * @author hervale211
 */
public class Paquet extends AbstractModeleEcoutable{
    
    private ArrayList<Carte> cartes;
    
    public Paquet(){
        cartes = new ArrayList<>();
    }
    
    public static Paquet creationPaquet52(){
        Paquet paquet52 = new Paquet();
        for(String valeur: Carte.VALEURS52){
            for(String couleur: Carte.COULEURS){
                paquet52.cartes.add(new Carte(couleur, valeur));
            }
        }
        return paquet52;
    }
    
    public static Paquet creationPaquet32(){
        Paquet paquet32 = new Paquet();
        for(String valeur: Carte.VALEURS32){
            for(String couleur: Carte.COULEURS){
                paquet32.cartes.add(new Carte(couleur, valeur));
            }
        }
        return paquet32;
    }
    
    @Override
    public String toString(){
        for(Carte c: cartes){
            System.out.println(c);
        }
        return "";
    }

    public Carte piocher(){
        if (cartes.isEmpty()) return null;
        return cartes.remove(0);
    }

    public void ajouteCarte(Carte c){
        cartes.add(c);
        fireChangement();
    }

    public Carte retirerCarte() {
        if (cartes.isEmpty()) return null;
        Carte c = cartes.remove(cartes.size() - 1);
        fireChangement();
        return c;
    }

    public void melanger(){
        Collections.shuffle(cartes);
        fireChangement();
    }

    public int taille(){
        return cartes.size();
    }

    public ArrayList<Carte> getCartes() {
        return cartes;
    }
}
