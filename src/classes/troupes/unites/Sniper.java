package classes.troupes.unites;

import classes.jeu.Camp;
import classes.troupes.categories.Unite_distance;

public class Sniper extends Unite_distance {

    public Sniper(Camp camp) {
        super(camp,  200, 150, 60, 2.5, 5, 100, 220);
    }
    @Override
    protected String getNom() { return "units/cave/melee/walk/cave_melee_walk"; }

    @Override
    protected int getNbImages() { return 4; }
}
