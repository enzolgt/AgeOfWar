package classes.troupes.categories;

import classes.jeu.Camp;
import classes.troupes.Troupe;

public abstract class Unite_distance extends Troupe{

    public Unite_distance(Camp camp,int position, int cout, int pv, int degats, double cadence,double tempsProd, int recompenseXp, int recompenseOr) {
        super(camp,position, cout, pv, degats, cadence, tempsProd, recompenseXp, recompenseOr, 120);
    }
}