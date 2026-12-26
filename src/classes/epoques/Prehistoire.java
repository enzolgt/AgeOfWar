package classes.epoques;

import classes.jeu.Camp;
import classes.troupes.*;
import classes.troupes.unites.Clubman;
import classes.troupes.unites.Dino;
import classes.troupes.unites.Lanceur;

public class Prehistoire extends Epoque {
    public Prehistoire() { super("Préhistoire", 200); }

    @Override
    public Troupe creerTroupe(int rang, Camp camp) {
        if (rang == 1) return new Clubman(camp);
        if (rang == 2) return new Lanceur(camp);
        return new Dino(camp);
    }

    @Override
    public Epoque suivante() { return new MoyenAge(); }
    @Override
    public String getImageBase() { return "bases/cave/base/base.png"; }
}
