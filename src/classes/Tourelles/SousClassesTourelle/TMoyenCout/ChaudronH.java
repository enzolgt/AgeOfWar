package SousClassesTourelle.TMoyenCout;

import SousClassesTourelle.TmoyenCout;
import classes.jeu.Camp;

public class ChaudronH extends TmoyenCout {
    public ChaudronH(Camp camp, double position) {
        super(camp, position,350, 35, 40, 1.5);
    } 
    @Override
    public String getNom() { return "bases/knight/turret_2/cave_turret_2_attack"; }
    public int getNbImages(){ return 99;}
}
