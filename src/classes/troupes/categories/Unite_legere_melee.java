package classes.troupes.categories;

import classes.jeu.Camp;
import classes.jeu.Cible;
import classes.jeu.Jeu;
import classes.troupes.Troupe;

public abstract class Unite_legere_melee extends Troupe{

    protected Unite_legere_melee(Camp camp,int position, int cout, int pv, int degats, double cadence,double tempsProd, int recompenseXp, int recompenseOr) {
        super(camp,position, cout, pv, degats, cadence, tempsProd, recompenseXp, recompenseOr, 40);
    }

    @Override
    public void attaquer(Cible c, Jeu jeu) { c.subirDegats(degats); }
}
