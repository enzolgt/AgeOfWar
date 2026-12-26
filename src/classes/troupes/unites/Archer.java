package classes.troupes.unites;

import classes.jeu.Camp;
import classes.troupes.categories.Unite_distance;

public class Archer extends Unite_distance{

    public Archer(Camp camp) {
        super(camp, 60, 80, 25, 2, 4, 40, 70);
    }
    @Override
    protected String getNom() { return "units/knight/range/walk/knight_range_walk"; }

    @Override
    protected int getNbImages() { return 40; }
}