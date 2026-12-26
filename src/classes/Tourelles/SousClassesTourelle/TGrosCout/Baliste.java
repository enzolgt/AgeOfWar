package SousClassesTourelle.TGrosCout;

import SousClassesTourelle.TgrosCout;
import classes.jeu.Camp;

public class Baliste extends TgrosCout {
    public Baliste(Camp camp, double position) {
        super(camp, position,500, 50, 200, 2);
    }
    @Override
    public String getNom() { return "bases/knight/turret_3/cave_turret_3_attack"; }
    public int getNbImages(){ return 77;}
}
