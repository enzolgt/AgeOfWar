package SousClassesTourelle.FaibleCout;

import SousClassesTourelle.TfaibleCout;
import classes.jeu.Camp;

public class LancePierre extends TfaibleCout {
    public LancePierre(Camp camp, double position) {
        super(camp, position,100, 10, 40, 1.5);
    }
    @Override
    public String getNom() { return "bases/cave/turret_1/cave_turret_1_attack"; }
    public int getNbImages(){ return 32;}
}