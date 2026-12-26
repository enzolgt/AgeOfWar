package classes.troupes.unites;

import classes.jeu.Camp;
import classes.troupes.categories.Unite_lourde;

public class Cavalier extends Unite_lourde {

    public Cavalier(Camp camp) {
        super(camp,  120, 160, 35, 2, 5, 60, 110);
    }
    @Override
    protected String getNom() { return "units/knight/tank/walk/knight_tank_walk"; }

    @Override
    protected int getNbImages() { return 40; }
     
    
}
