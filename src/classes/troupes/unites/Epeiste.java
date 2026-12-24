package classes.troupes.unites;

import classes.jeu.Camp;
import classes.jeu.Cible;
import classes.jeu.Jeu;
import classes.troupes.categories.Unite_legere_melee;

public class Epeiste extends Unite_legere_melee {

    public Epeiste(Camp camp, int pv, int degats, double cadence,double tempsProd, int recompenseXp, int recompenseOr) {
        super(camp, 30, 100, 20, 1.5, 3, 25, 40);
    }

}
