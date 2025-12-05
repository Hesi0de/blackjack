package cartes.vue;

import javax.swing.*;
import java.awt.*;
import cartes.controleur.*;
import cartes.modele.*;
import cartes.util.FabriqueJeu;
import cartes.util.FabriqueJeu52;

public class FenetreJeu extends JFrame {

    public FenetreJeu() {

        setTitle("Jeu de 52 cartes");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        FabriqueJeu fabrique52 = new FabriqueJeu52();
        Paquet pioche = fabrique52.creerPaquet(); 
        Paquet main = new Paquet(); 
        Paquet defausse = new Paquet(); 


        JLabel titre = new JLabel("Jeu de 52 cartes", SwingConstants.CENTER);
        titre.setFont(new Font("Arial", Font.BOLD, 20));
        add(titre, BorderLayout.NORTH);


        JPanel centre = new JPanel();
        centre.setLayout(new BoxLayout(centre, BoxLayout.Y_AXIS));
        add(centre, BorderLayout.CENTER);


        JPanel pPioche = new JPanel();
        pPioche.setLayout(new BoxLayout(pPioche, BoxLayout.Y_AXIS));
        pPioche.add(new JLabel("PIOCHE"));

        VuePaquetCache vuePioche = new VuePaquetCache(pioche);
        pPioche.add(vuePioche);

        centre.add(pPioche);


        JPanel pMain = new JPanel();
        pMain.setLayout(new BoxLayout(pMain, BoxLayout.Y_AXIS));

        pMain.add(new JLabel("MAIN"));

        JPanel boutonsMain = new JPanel();
        JButton triHMain = new JButton("Tri par hauteur");
        JButton triCMain = new JButton("Tri par couleur");


        boutonsMain.add(triHMain);
        boutonsMain.add(triCMain);
        pMain.add(boutonsMain);

        VuePaquetVisible vueMain = new VuePaquetVisible(main);
        pMain.add(vueMain);

        centre.add(pMain);

        JPanel pDef = new JPanel();
        pDef.setLayout(new BoxLayout(pDef, BoxLayout.Y_AXIS));

        pDef.add(new JLabel("DEFAUSSE"));

        JPanel boutonsDef = new JPanel();
        JButton triHDef = new JButton("Tri par hauteur");
        JButton triCDef = new JButton("Tri par couleur");


        boutonsDef.add(triHDef);
        boutonsDef.add(triCDef);
        pDef.add(boutonsDef);

        VuePaquetVisible vueDef = new VuePaquetVisible(defausse);
        pDef.add(vueDef);

        centre.add(pDef);


        new ControleurPiocheVersPaquet(vuePioche, main);


        new ControleurChoixCarteVersPaquet(vueMain, defausse);

        new ControleurChoixCarteVersPaquet(vueDef, pioche);

        setVisible(true);

        new FenetrePiocheVisible(pioche);

        triHMain.addActionListener(e -> {
            main.trierParHauteur();
            vueMain.repaint(); 
        });
        
        triCMain.addActionListener(e -> {
            main.trierParCouleur();
            vueMain.repaint(); 
        });

        triHDef.addActionListener(e -> {
            defausse.trierParHauteur();
            vueDef.repaint();
        });

        triCDef.addActionListener(e -> {
            defausse.trierParCouleur();
            vueDef.repaint(); 
        });

        vueMain.repaint(); 
        vueDef.repaint();  
    }
}
