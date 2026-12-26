package SousClassesTourelle.TMoyenCout;

import SousClassesTourelle.TmoyenCout;
import classes.jeu.Camp;

public class FrondeLourde extends TmoyenCout {
    public FrondeLourde(Camp camp, double position) {
        super(camp, position,150, 15, 30, 2.0);
    }
    @Override
    public String getNom() { return "bases/cave/turret_2/cave_turret_2_attack"; }
    public int getNbImages(){ return 10;}
}
