package cartes.vue;

import java.awt.*;
import cartes.modele.Paquet;

public class VuePaquetVisible extends VuePaquet {

    private static final int largeurCarte = 60;
    private static final int hauteurCarte = 100;
    private static final int espaceEntreCarte = 10;

    public VuePaquetVisible(Paquet paquet) {
        super(paquet);
        tailleMiseAJour();
    }


    private void tailleMiseAJour() {
        int taille = getPaquet().taille();
        setPreferredSize(new Dimension(taille * (largeurCarte + espaceEntreCarte) + 20, hauteurCarte + 20));
    }

    @Override
    protected void paintComponent(Graphics gr) {
        super.paintComponents(gr);

        int taille = getPaquet().taille();

        for (int i = 0; i < taille; i++) {
            int x = 10 + i * (largeurCarte + espaceEntreCarte);
            int y = 10;

            
            String couleur = getPaquet().getCartes().get(i).getCouleur();
            String valeur = getPaquet().getCartes().get(i).getValeur();

          
            gr.setColor(Color.WHITE);  
            gr.fillRoundRect(x, y, largeurCarte, hauteurCarte, 10, 10); 

            
            if (couleur.equals("coeur") || couleur.equals("carreau")) {
                gr.setColor(Color.RED); 
            } else {
                gr.setColor(Color.BLACK); 
            }
            gr.drawRoundRect(x, y, largeurCarte, hauteurCarte, 10, 10);  

        
            gr.setColor(Color.BLACK);  

   
            gr.drawString(valeur, x + 5, y + 20);

            gr.drawString(couleur, x + 5, y + 40);
        }
    }


    public void mettreAJour() {
        repaint();  
        tailleMiseAJour();  
    }
}
