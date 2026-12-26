package classes.epoques;

import SousClassesTourelle.Tourelle;
import SousClassesTourelle.FaibleCout.Arbalete;
import SousClassesTourelle.TGrosCout.Baliste;
import SousClassesTourelle.TMoyenCout.ChaudronH;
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
    public Tourelle creerTourelle(int rang, Camp camp, double position) {   
        if (rang == 1) return new Arbalete(camp, position);
        if (rang == 2) return new ChaudronH(camp, position);
        return new Baliste(camp, position);
    }
    @Override
    public Epoque suivante() { return new Moderne(); }
    @Override
    public String getImageBase() { return "bases/knight/base/base.png"; }
}
