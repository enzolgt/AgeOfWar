package classes.troupes.unites;

import classes.jeu.Camp;
import classes.troupes.categories.Unite_lourde;

public class Dino extends Unite_lourde{

    public Dino(Camp camp) {
        super(camp, 60, 90, 20, 2, 4, 25, 50);
    }
    @Override
    protected String getNom() { return "units/cave/melee/walk/cave_melee_walk"; }

    @Override
    protected int getNbImages() { return 4; }
}
