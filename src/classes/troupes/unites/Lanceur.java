package classes.troupes.unites;

import classes.jeu.Camp;
import classes.jeu.Cible;
import classes.jeu.Jeu;
import classes.troupes.categories.Unite_distance;

public class Lanceur extends Unite_distance {

    public Lanceur(Camp camp, int pv, int degats, double cadence,double tempsProd, int recompenseXp, int recompenseOr) {
        super(camp,  30, 40, 15, 2, 3, 15, 35);
    }

}
