package classes.epoques;

import classes.jeu.Camp;
import classes.troupes.*;
import classes.troupes.unites.Archer;
import classes.troupes.unites.Cavalier;
import classes.troupes.unites.Epeiste;

public class MoyenAge extends Epoque {
    public MoyenAge() { super("Moyen Âge", 800); }

    @Override
    public Troupe creerTroupe(int rang, Camp camp) {
        if (rang == 1) return new Epeiste(camp);
        if (rang == 2) return new Archer(camp);
        return new Cavalier(camp);
    }

    @Override
    public Epoque suivante() { return new Moderne(); }
    @Override
    public String getImageBase() { return "bases/knight/base/base.png"; }
}
