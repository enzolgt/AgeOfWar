package main;

import classes.jeu.Jeu;
import classes.jeu.MoteurJeu;

/**
 * Classe de lancement du projet
 *
 * @author Le Guen Thomine Enzo
 * @author Lorenzo Lenfant
 */
public class Main {
    public static void main(String[] args) {
        MoteurJeu moteur = new MoteurJeu();
        moteur.boucle();
        
    }
}
