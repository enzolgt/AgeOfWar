package classes.troupes.unites;

import classes.jeu.Camp;
import classes.jeu.Cible;
import classes.jeu.Jeu;
import classes.troupes.categories.Unite_legere_melee;

public class Soldat extends Unite_legere_melee {

    public Soldat(Camp camp, int pv, int degats, double cadence,double tempsProd, int recompenseXp, int recompenseOr) {
        super(camp,  100, 200, 40, 1, 3, 60, 110);
    }

    
}
