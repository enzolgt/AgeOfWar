package classes.troupes.unites;

import classes.jeu.Camp;
import classes.jeu.Cible;
import classes.jeu.Jeu;
import classes.troupes.categories.Unite_distance;

public class Sniper extends Unite_distance {

    public Sniper(Camp camp,int position, int pv, int degats, double cadence,double tempsProd, int recompenseXp, int recompenseOr) {
        super(camp, position, 200, 150, 60, 2.5, 5, 100, 220);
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
