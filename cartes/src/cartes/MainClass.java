/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cartes;

import cartes.modele.Paquet;
import cartes.util.FabriqueJeu;
import cartes.util.FabriqueJeu32;
import cartes.util.FabriqueJeu52;


import cartes.vue.FenetreJeu;;

public class MainClass {
    public static void main(String[] args){
        // // 1. Test du jeu de 52 cartes (Blackjack)
        // System.out.println("--- Test Fabrique 52 Cartes ---");
        // FabriqueJeu fabrique52 = new FabriqueJeu52();
        // Paquet paquet52 = fabrique52.creerPaquet(); 
        // System.out.println(paquet52);
        
        // System.out.println("\n--- Test Fabrique 32 Cartes (paquet de Belote) ---");
        // // 2. Test du jeu de 32 cartes
        // FabriqueJeu fabrique32 = new FabriqueJeu32();
        // Paquet paquet32 = fabrique32.creerPaquet();
        // System.out.println(paquet32);      
        //  /*
        //  * Paquet p = new Paquet();
        //  * p.creationPaquet52();
        //  * System.out.println(p);
        //  * 
        //  * Paquet p32 = new Paquet();
        //  * p32.creationPaquet32();
        //  * System.out.println(p32);
        //  */
        javax.swing.SwingUtilities.invokeLater(() -> {
            new FenetreJeu();
        });

    }
}