package cartes.vue;

import cartes.modele.Paquet;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FenetrePiocheVisible extends JFrame {

    public FenetrePiocheVisible(Paquet pioche) {

        setTitle("A ne pas montrer aux joueurs");
        setSize(900, 300);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        add(new JLabel("PIOCHE visible", SwingConstants.CENTER), BorderLayout.NORTH);

        JPanel centre = new JPanel();
        centre.setLayout(new BoxLayout(centre, BoxLayout.Y_AXIS));
        add(centre, BorderLayout.CENTER);


        JPanel boutons = new JPanel();
        JButton boutonTriHauteur = new JButton("Tri par hauteur");
        JButton boutonTriCouleur = new JButton("Tri par couleur");
        

        boutons.add(boutonTriHauteur);
        boutons.add(boutonTriCouleur);
        centre.add(boutons);


        VuePaquetVisible vueVis = new VuePaquetVisible(pioche);
        centre.add(vueVis);


        boutonTriHauteur.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pioche.trierParHauteur();  
                vueVis.repaint();        
            }
        });


        boutonTriCouleur.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pioche.trierParCouleur(); 
                vueVis.repaint();   
            }
        });

        setVisible(true);
    }
}
