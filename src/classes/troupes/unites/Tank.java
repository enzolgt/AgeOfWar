package classes.troupes.unites;

import classes.jeu.Camp;
import classes.jeu.Cible;
import classes.jeu.Jeu;
import classes.troupes.categories.Unite_lourde;

public class Tank extends Unite_lourde{

    public Tank(Camp camp,int position, int pv, int degats, double cadence,double tempsProd, int recompenseXp, int recompenseOr) {
        super(camp, position, 400, 400, 80, 2, 7, 150, 300);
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





    @Override
    public void attaquer(Cible c, Jeu jeu) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'attaquer'");
    }

    

    
    
}
