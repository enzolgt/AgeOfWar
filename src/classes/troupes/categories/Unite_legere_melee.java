package classes.troupes.categories;

import classes.troupes.Troupes;

public abstract class Unite_legere_melee extends Troupes{

    public Unite_legere_melee(int cout, int attaque, int pv, Double cadence, int temps_production, int portee,int recompenseOr, int recompenseXp,int position, int vitesse, int direction) {
        super(cout, attaque, pv, cadence, temps_production, portee, recompenseOr, recompenseXp, position, vitesse, direction);
    }
    
}
