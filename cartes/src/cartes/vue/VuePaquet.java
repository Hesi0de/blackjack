package cartes.vue;

import cartes.modele.EcouteurModele;
import cartes.modele.Paquet;

public class VuePaquet implements EcouteurModele{

    private Paquet paquet;

    public VuePaquet(Paquet paquet){
        this.paquet = paquet;
        paquet.ajoutEcouteur(this);
    }

    @Override
    public void modeleMisAJour(Object source) {
        afficher();
    }
    
    public void afficher(){
        System.out.println("contenu du paquet");
        System.err.println(paquet);
    }   
}
