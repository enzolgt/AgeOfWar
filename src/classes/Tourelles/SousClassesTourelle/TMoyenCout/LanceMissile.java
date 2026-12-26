package SousClassesTourelle.TMoyenCout;

import SousClassesTourelle.TmoyenCout;
import classes.jeu.Camp;

public class LanceMissile extends TmoyenCout {
    public LanceMissile(Camp camp, double position) {
        super(camp, position,800, 70, 200, 1.5);
    }
    @Override
    public String getNom() { return "bases/miltary/turret_2/cave_turret_2_attack"; }
    public int getNbImages(){ return 40;}
}
