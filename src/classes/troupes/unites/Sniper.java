package classes.troupes.unites;

import classes.jeu.Camp;
import classes.jeu.Cible;
import classes.jeu.Jeu;
import classes.troupes.categories.Unite_distance;

public class Sniper extends Unite_distance {

    public Sniper(Camp camp, int pv, int degats, double cadence,double tempsProd, int recompenseXp, int recompenseOr) {
        super(camp,  200, 150, 60, 2.5, 5, 100, 220);
    }

}
