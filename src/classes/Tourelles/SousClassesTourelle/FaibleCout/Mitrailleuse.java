package SousClassesTourelle.FaibleCout;

import SousClassesTourelle.TfaibleCout;
import classes.jeu.Camp;

public class Mitrailleuse extends TfaibleCout {
    public Mitrailleuse(Camp camp, double position, double chrono) {
        super(camp, position,600, 30, 100, 2, chrono);
    }
}