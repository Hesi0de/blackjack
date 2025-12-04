/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cartes;


import cartes.vue.FenetreJeu;;

/**
 *
 * @author hervale211
 */
public class MainClass {
    public static void main(String[] args) {
        /*
         * Paquet p = new Paquet();
         * p.creationPaquet52();
         * System.out.println(p);
         * 
         * Paquet p32 = new Paquet();
         * p32.creationPaquet32();
         * System.out.println(p32);
         */
        javax.swing.SwingUtilities.invokeLater(() -> {
            new FenetreJeu();
        });

    }
}
