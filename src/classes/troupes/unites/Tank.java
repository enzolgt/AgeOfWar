package classes.troupes.unites;

import classes.jeu.Cible;
import classes.troupes.categories.Unite_lourde;

public class Tank extends Unite_lourde{

    public Tank(int position, int vitesse, int direction){
        super(400, 80, 400,  2.0, 7, 10, 300, 150, position, vitesse, direction);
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
