package classes.troupes.unites;

import classes.jeu.Camp;
import classes.troupes.categories.Unite_lourde;

public class Tank extends Unite_lourde{

    public Tank(Camp camp) {
        super(camp,  400, 400, 80, 2, 7, 150, 300);
    }
    @Override
    protected String getNom() { return "units/miltary/tank/walk/miltary_tank_walk"; }

    @Override
    protected int getNbImages() { return 10; }
}
