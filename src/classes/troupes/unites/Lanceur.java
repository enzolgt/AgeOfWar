package classes.troupes.unites;

import classes.jeu.Camp;
import classes.troupes.categories.Unite_distance;

public class Lanceur extends Unite_distance {

    public Lanceur(Camp camp) {
        super(camp,  30, 40, 15, 2, 3, 15, 35);
    }
    @Override
    protected String getNom() { return "units/cave/range/walk/cave_range_walk"; }

    @Override
    protected int getNbImages() { return 43; }

}
