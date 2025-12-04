package cartes.vue;


import java.awt.*;

import cartes.modele.Paquet;



public class VuePaquetCache extends VuePaquet {

    
    public VuePaquetCache(Paquet paquet){
        super(paquet);
        setPreferredSize(new Dimension(80, 120)); 
    }


    @Override
    protected void paintComponent(Graphics gr){
        super.paintComponents(gr);    

        int epaisseurPaquet = getPaquet().taille();
        if(epaisseurPaquet <= 0){
            return;
        }

        int epaisseur = Math.min(epaisseurPaquet, 20); 
        
        for(int i = epaisseur-1; i >0; i--){
            int decalageCarte = i*2;
            gr.setColor(Color.BLACK);
            gr.fillRoundRect(10-decalageCarte, 10-decalageCarte, 60,100, 10, 10);
        }
        gr.setColor(Color.WHITE);
        gr.fillRoundRect(10,10,60,100, 10,10);

        gr.setColor(Color.BLACK);
        gr.drawLine(20,20,60,90);
        gr.drawLine(60,20,20,90);
        gr.drawRoundRect(10,10,60,100, 10,10);

    }

}
