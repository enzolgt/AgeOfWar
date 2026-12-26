package classes.epoques;

import SousClassesTourelle.Tourelle;
import SousClassesTourelle.FaibleCout.LancePierre;
import SousClassesTourelle.TGrosCout.Catapulte;
import SousClassesTourelle.TMoyenCout.FrondeLourde;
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
    public Tourelle creerTourelle(int rang, Camp camp, double position) {   
        if (rang == 1) return new LancePierre(camp, position);
        if (rang == 2) return new FrondeLourde(camp, position);
        return new Catapulte(camp, position);
    }

    @Override
    public Epoque suivante() { return new MoyenAge(); }
    @Override
    public String getImageBase() { return "bases/cave/base/base.png"; }
}
