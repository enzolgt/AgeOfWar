package classes.troupes.unites;

import classes.jeu.Cible;
import classes.troupes.categories.Unite_lourde;

public class Cavalier extends Unite_lourde {

    public Cavalier(int position, int vitesse, int direction) {
        super(120, 35, 160, 2.0, 5, 10, 110, 60, position, vitesse, direction);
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
