package classes.troupes.unites;

import classes.jeu.Camp;
import classes.jeu.Cible;
import classes.jeu.Jeu;
import classes.troupes.categories.Unite_lourde;

public class Tank extends Unite_lourde{

    public Tank(Camp camp, int pv, int degats, double cadence,double tempsProd, int recompenseXp, int recompenseOr) {
        super(camp,  400, 400, 80, 2, 7, 150, 300);
    }
    
}
