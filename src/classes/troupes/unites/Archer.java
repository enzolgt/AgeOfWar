package classes.troupes.unites;

import classes.jeu.Cible;
import classes.troupes.categories.Unite_distance;

public class Archer extends Unite_distance{

    public Archer(int position, int vitesse, int direction) {
        super(60, 25, 80, 2.0, 4, 100, 70, 40, position, vitesse, direction);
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
    public void attaquer(Cible cible) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'attaquer'");
    }


    
}
