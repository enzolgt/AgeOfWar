package classes.epoques;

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
    public Epoque suivante() { return null; }
    @Override
    public String getImageBase() { return "bases/miltary/base/base.png"; }
}
