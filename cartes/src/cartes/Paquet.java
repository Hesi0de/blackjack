/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cartes;
import java.util.ArrayList;

/**
 *
 * @author hervale211
 */
public class Paquet extends AbstractModeleEcoutable{
    
    private static ArrayList<Carte> cartes;
    
    public Paquet(){
        cartes = new ArrayList<>();
    }
    
    public Paquet creationPaquet52(){
        Paquet paquet52 = new Paquet();
        for(String valeur: Carte.VALEURS52){
            for(String couleur: Carte.COULEURS){
                cartes.add(new Carte(couleur, valeur));
            }
        }
        return paquet52;
    }
    
    public Paquet creationPaquet32(){
        Paquet paquet32 = new Paquet();
        for(String valeur: Carte.VALEURS32){
            for(String couleur: Carte.COULEURS){
                cartes.add(new Carte(couleur, valeur));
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
}
