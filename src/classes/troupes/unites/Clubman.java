package classes.troupes.unites;

import classes.jeu.Camp;
import classes.jeu.Cible;
import classes.troupes.categories.Unite_legere_melee;

public class Clubman extends Unite_legere_melee {

    public Clubman(Camp camp,int position, int pv, int degats, double cadence,double tempsProd, int recompenseXp, int recompenseOr) {
        super(camp, position, 15, 50, 10, 1.5, 2, 10, 20);
    }


    

    @Override
    public void attaquer(Cible cible) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'attaquer'");
    }




    @Override
    public double getPosition() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getPosition'");
    }




    @Override
    public void subirDegats(int degats) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'subirDegats'");
    }




    @Override
    public boolean estDetruite() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'estDetruite'");
    }

    
    
}
