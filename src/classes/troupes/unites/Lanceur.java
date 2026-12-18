package classes.troupes.unites;

import classes.jeu.Cible;
import classes.troupes.categories.Unite_distance;

public class Lanceur extends Unite_distance {

    public Lanceur(int position, int vitesse, int direction) {
        super(30, 15, 40, 2.0, 3, 100, 35, 15, position, vitesse, direction);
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
