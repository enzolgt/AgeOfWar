package SousClassesTourelle.TGrosCout;

import SousClassesTourelle.TgrosCout;
import classes.jeu.Camp;

public class Catapulte extends TgrosCout {
    public Catapulte(Camp camp, double position) {
        super(camp, position,200, 25, 100, 3);
    }
    @Override
    public String getNom() { return "bases/cave/turret_3/cave_turret_3_attack"; }
    public int getNbImages(){ return 55;}
}

