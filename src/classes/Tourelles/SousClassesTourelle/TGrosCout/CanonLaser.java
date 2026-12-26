package SousClassesTourelle.TGrosCout;

import SousClassesTourelle.TgrosCout;
import classes.jeu.Camp;

public class CanonLaser extends TgrosCout {
    public CanonLaser(Camp camp, double position) {
        super(camp, position,1000, 120, 250, 2);
    }
    @Override
    public String getNom() { return "bases/miltary/turret_3/cave_turret_3_attack"; }
    public int getNbImages(){ return 40;}
}
