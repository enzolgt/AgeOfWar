package classes.troupes.unites;

import classes.jeu.Camp;
import classes.jeu.Cible;
import classes.jeu.Jeu;
import classes.troupes.categories.Unite_lourde;

public class Dino extends Unite_lourde{

    public Dino(Camp camp, int pv, int degats, double cadence,double tempsProd, int recompenseXp, int recompenseOr) {
        super(camp, 60, 90, 20, 2, 4, 25, 50);
    }
}
