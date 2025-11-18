/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cartes.modele;
import java.util.ArrayList;

/**
 *
 * @author hervale211
 */
public abstract class AbstractModeleEcoutable{
    private ArrayList<EcouteurModele> ecouteurs = new ArrayList<>();
    
    public void ajoutEcouteur(EcouteurModele e){
        ecouteurs.add(e);
    }
    
    public void retraitEcouteur(EcouteurModele e){
        ecouteurs.remove(e);
    }
    
    protected void fireChangement(){
        for(EcouteurModele e: ecouteurs){
            e.modeleMisAJour(this);
        }
    }
}