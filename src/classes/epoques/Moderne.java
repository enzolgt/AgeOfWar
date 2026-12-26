package classes.epoques;

import SousClassesTourelle.Tourelle;
import SousClassesTourelle.FaibleCout.Mitrailleuse;
import SousClassesTourelle.TGrosCout.CanonLaser;
import SousClassesTourelle.TMoyenCout.LanceMissile;
import classes.jeu.Camp;
import classes.troupes.*;
import classes.troupes.unites.Sniper;
import classes.troupes.unites.Soldat;
import classes.troupes.unites.Tank;

public class Moderne extends Epoque {
    public Moderne() { super("Moderne", 0); }

    @Override
    public Troupe creerTroupe(int rang, Camp camp) {
        if (rang == 1) return new Soldat(camp);
        if (rang == 2) return new Sniper(camp);
        return new Tank(camp);
    }
    @Override
    public Tourelle creerTourelle(int rang, Camp camp, double position) {   
        if (rang == 1) return new Mitrailleuse(camp, position);
        if (rang == 2) return new LanceMissile(camp, position);
        return new CanonLaser(camp, position);
    }
    @Override
    public Epoque suivante() { return null; }
    @Override
    public String getImageBase() { return "bases/miltary/base/base.png"; }
}
