package SousClassesTourelle.FaibleCout;

import SousClassesTourelle.TfaibleCout;
import classes.jeu.Camp;

public class LancePierre extends TfaibleCout {
    public LancePierre(Camp camp, double position, double chrono) {
        super(camp, position,100, 10, 40, 1.5, chrono);
    }
}