package SousClassesTourelle.FaibleCout;

import SousClassesTourelle.TfaibleCout;
import classes.jeu.Camp;

public class Arbalete extends TfaibleCout {
    public Arbalete(Camp camp, double position) {
        super(camp, position,250, 20, 100, 1.0);
    }
    @Override
    public String getNom() { return "bases/knight/turret_1/cave_turret_1_attack"; }
    public int getNbImages(){ return 99;}
}