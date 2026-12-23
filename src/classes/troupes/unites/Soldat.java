package classes.troupes.unites;

import classes.jeu.Camp;
import classes.jeu.Cible;
import classes.jeu.Jeu;
import classes.troupes.categories.Unite_legere_melee;

public class Soldat extends Unite_legere_melee {

    public Soldat(Camp camp,int position, int pv, int degats, double cadence,double tempsProd, int recompenseXp, int recompenseOr) {
        super(camp, position, 100, 200, 40, 1, 3, 60, 110);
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
