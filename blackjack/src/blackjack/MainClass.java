/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package blackjack;

import cartes.Carte;

/**
 *
 * @author hervale211
 */
public class MainClass {
    public static void main(String[] args){
        Carte c = new Carte("pique", "10");
        System.out.println("Carte de blackjack: " + c);
    }
}