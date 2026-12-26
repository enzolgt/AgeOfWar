package classes.troupes.unites;

import classes.jeu.Camp;
import classes.troupes.categories.Unite_legere_melee;

public class Clubman extends Unite_legere_melee {

    public Clubman(Camp camp) {
        super(camp, 15, 50, 10, 1.5, 2, 10, 20);
    }
    @Override
    protected String getNom() { return "units/cave/melee/walk/cave_melee_walk"; }

    @Override
    protected int getNbImages() { return 43; }
}