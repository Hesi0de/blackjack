/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cartes.modele;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Random;
import java.util.List;

/**
 *
 * @author hervale211
 */
public class Paquet extends AbstractModeleEcoutable {

    private ArrayList<Carte> cartes;

    private Random random = new Random();

    public Paquet() {
        cartes = new ArrayList<>();
    }

    public static Paquet creationPaquet52() {
        Paquet paquet52 = new Paquet();
        for (String valeur : Carte.VALEURS52) {
            for (String couleur : Carte.COULEURS) {
                paquet52.cartes.add(new Carte(couleur, valeur));
            }
        }
        return paquet52;
    }

    public static Paquet creationPaquet32() {
        Paquet paquet32 = new Paquet();
        for (String valeur : Carte.VALEURS32) {
            for (String couleur : Carte.COULEURS) {
                paquet32.cartes.add(new Carte(couleur, valeur));
            }
        }
        return paquet32;
    }

    @Override
    public String toString() {
        for (Carte c : cartes) {
            System.out.println(c);
        }
        return "";
    }

    public Carte piocher() {
        if (cartes.isEmpty())
            return null;
        fireChangement();
        return cartes.remove(0);
    }

    public void ajouteCarte(Carte c) {
        cartes.add(c);
        fireChangement();
    }

    public Carte retirerCarte() {
        if (cartes.isEmpty())
            return null;
        Carte c = cartes.remove(cartes.size() - 1);
        fireChangement();
        return c;
    }

    public Carte retirerUneCarte(int index) {
        if (index < 0 || index >= cartes.size()) {
            return null;
        }
        Carte c = cartes.remove(index);
        fireChangement();
        return c;
    }

    public void melanger() {
        Collections.shuffle(cartes);
        fireChangement();
    }

    public int taille() {
        return cartes.size();
    }

    public ArrayList<Carte> getCartes() {
        return cartes;
    }

    public void ajouterDessous(Carte carte) {
        cartes.add(0, carte);
        fireChangement();
    }

    public Carte tirerAlea() {
        if (cartes.isEmpty())
            return null;
        int index = random.nextInt(cartes.size());
        Carte c = cartes.remove(index);
        fireChangement();
        return c;
    }

    public void couper() {
        if (cartes.size() <= 6)
            return; // Trop petit pour couper
        int position = 3 + random.nextInt(cartes.size() - 6);
        List<Carte> haut = new ArrayList<>(cartes.subList(0, position));
        List<Carte> bas = new ArrayList<>(cartes.subList(position, cartes.size()));
        cartes.clear();
        cartes.addAll(bas);
        cartes.addAll(haut);
        fireChangement();
    }

    public void trierParCouleur() {
        Collections.sort(cartes, (c1, c2) -> c1.getCouleur().compareTo(c2.getCouleur()));
        fireChangement();
    }

    public void trierParHauteur() {
        Collections.sort(cartes, (c1, c2) -> {
            String[] ordreHauteur = { "2", "3", "4", "5", "6", "7", "8", "9", "10", "valet", "dame", "roi", "as" };
            int index1 = Arrays.asList(ordreHauteur).indexOf(c1.getValeur());
            int index2 = Arrays.asList(ordreHauteur).indexOf(c2.getValeur());
            return Integer.compare(index1, index2);
        });
        fireChangement(); 
    }

}
