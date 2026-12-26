package classes.troupes.unites;

import classes.jeu.Camp;
import classes.troupes.categories.Unite_legere_melee;

public class Soldat extends Unite_legere_melee {

    public Soldat(Camp camp) {
        super(camp,  100, 200, 40, 1, 3, 60, 110);
    }
    @Override
    protected String getNom() { return "units/miltary/melee/walk/miltary_melee_walk"; }

    @Override
    protected int getNbImages() { return 49; }
    
}
