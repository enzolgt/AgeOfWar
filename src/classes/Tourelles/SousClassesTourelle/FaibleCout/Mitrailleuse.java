package SousClassesTourelle.FaibleCout;

import SousClassesTourelle.TfaibleCout;
import classes.jeu.Camp;

public class Mitrailleuse extends TfaibleCout {
    public Mitrailleuse(Camp camp, double position) {
        super(camp, position,600, 30, 100, 2);
    }
    @Override
    public String getNom() { return "bases/miltary/turret_1/cave_turret_1_attack"; }
    public int getNbImages(){ return 45;}
}